#include <stdio.h>
#include <signal.h>
#include <stdlib.h>
#include <string.h>
#include <fcntl.h>
#include <unistd.h>

static volatile sig_atomic_t count = 0;

int main(int argc, char **argv)
{
    int nread, nwrite, p0p1[2], p2p0[2], pid1, pid2, fd;
    char nome[20], path[100], buffer[1024];

    if (argc != 3) 
    {
		printf("errore: numero sbagliato di parametri\n");
		exit(1);
	}

    if (argv[1][0] == '/')     
    {
        printf("errore: il percorso deve essere relativo\n");
        exit(2);
    }

    fd = open(argv[1], O_DIRECTORY);
	if (fd < 0) 
    {
		perror("P0: open");
		exit(3);
	}
	close(fd);

    sprintf(path, "%s/%s.txt", argv[1], argv[2]);
	fd = open(path, O_RDONLY);
	if (fd < 0) 
    {
		perror("P0: open");
		exit(4);
	}
	close(fd);

    if (pipe(p0p1) < 0) 
    {
		perror("P0: pipe p0p1");
		exit(5);
	}

	if (pipe(p2p0) < 0) 
    {
		perror("P0: pipe p2p0");
		exit(6);
	}

    pid1 = fork();
	if (pid1 < 0) 
    {
		perror("P0: fork");
		exit(7);
	}
    if(pid1 == 0)
    {
        close(p0p1[1]);
        close(p2p0[0]);

        while(1)
        {
            nread = read(p0p1[0], nome, sizeof(nome) - 1);
            if(nread < 0)
            {
                printf("errore p1 read\n");
            }
            nome[nread] = "\0";

            pid2 = fork();
            if(pid2 == 0)
            {
                close(p0p1[0]);
                close(1);
                dup(p2p0[1]);
                close(p2p0[1]);

                execlp("grep", "grep", nome, path, (char *)0);
                printf("errore grep p2");
                exit(10);
            }

            wait(NULL);
        }
    }

    close(p0p1[0]);
    close(p2p0[1]);

	while (1) {

		printf("inserire refertatore\n");
		scanf("%s", nome);

		// P0 invia refertatore a P1
		nwrite = write(p0p1[1], nome, strlen(nome) + 1);
		if (nwrite != (int) (strlen(nome) + 1)){
			perror("P0: write");
			exit(11);
		}

		// P0 legge e stampa i risultati inviati da P2
		nread = read(p2p0[0], buffer, sizeof(buffer) - 1); 
		if (nread < 0) {
			perror("P0: read");
			exit(12);
		}
		buffer[nread] = '\0';
		printf("%s\n", buffer);

		// incremento contatore byte ricevuti
		count += nread;
	}	

	return 0;
}