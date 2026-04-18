import pandas as pd
import matplotlib.pyplot as plt
from matplotlib.animation import FuncAnimation, FFMpegWriter

# 1. Carrega os dados gerados pelo Java
df = pd.read_csv('..\\benchmark\\benchmark_results.csv')

# 2. Agrupa os dados pelas colunas de Operação e Posição
grupos = df.groupby(['Operation', 'Position'])

# O tempo alvo para cada vídeo em segundos
DURACAO_ALVO_SEGUNDOS = 5

print(f"Encontradas {len(grupos)} combinações. Iniciando a renderização dos vídeos...")

# 3. Loop principal: cria um vídeo para cada combinação
for (operacao, posicao), df_sub in grupos:
    print(f"-> Gerando vídeo para: {operacao} at {posicao}...")
    
    # Ordena por tamanho para garantir que a linha cresça na ordem certa
    df_sub = df_sub.sort_values(by='Size').reset_index(drop=True)
    
    # Configura o gráfico para este vídeo específico
    fig, ax = plt.subplots(figsize=(10, 6), dpi=120)
    
    # Ajusta os limites dinamicamente baseados SÓ nos dados dessa operação
    ax.set_xlim(df_sub['Size'].min(), df_sub['Size'].max())
    max_tempo = max(df_sub['TimeArrayList'].max(), df_sub['TimeLinkedList'].max())
    ax.set_ylim(0, max_tempo * 1.1) # 10% de folga no topo
    
    ax.set_title(f"Operação: {operacao} | Posição: {posicao}", fontsize=14, fontweight='bold')
    ax.set_xlabel('Tamanho da Lista (N)', fontsize=12)
    ax.set_ylabel('Tempo (Nanosegundos)', fontsize=12)
    ax.grid(True, linestyle='--', alpha=0.6)
    
    # Prepara as linhas
    linha_array, = ax.plot([], [], label='ArrayList', color='red', linewidth=3)
    linha_linked, = ax.plot([], [], label='LinkedList', color='blue', linewidth=3)
    ax.legend(loc='upper left')

    def init():
        linha_array.set_data([], [])
        linha_linked.set_data([], [])
        return linha_array, linha_linked

    def update(frame):
        dados_ate_agora = df_sub.iloc[:frame+1]
        linha_array.set_data(dados_ate_agora['Size'], dados_ate_agora['TimeArrayList'])
        linha_linked.set_data(dados_ate_agora['Size'], dados_ate_agora['TimeLinkedList'])
        return linha_array, linha_linked

    # Calcula o FPS para que o vídeo tenha exatamente a duração alvo
    total_frames = len(df_sub)
    fps_calculado = total_frames / DURACAO_ALVO_SEGUNDOS
    
    # Evita erros se o FPS calculado for muito baixo (ex: menos de 1 frame por segundo)
    fps_calculado = max(1, fps_calculado)

    # Cria a animação
    ani = FuncAnimation(fig, update, frames=total_frames, init_func=init, blit=True)
    
    # Salva o vídeo com o nome da operação e posição
    nome_arquivo = f"{operacao}_{posicao}.mp4"
    writer = FFMpegWriter(fps=fps_calculado, bitrate=1800)
    ani.save(nome_arquivo, writer=writer)
    
    # FECHA a figura para liberar a memória RAM do seu PC antes de ir pro próximo vídeo
    plt.close(fig)

print("\nSucesso! Todos os vídeos foram gerados.")