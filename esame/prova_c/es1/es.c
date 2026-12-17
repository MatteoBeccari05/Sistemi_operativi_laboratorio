#include <stdio.h> 
#include <stdlib.h> 
#include <string.h> 
#include <unistd.h> 
#include <fcntl.h>
#include <signal.h> 
#include <dirent.h> 
#include <sys/wait.h>

int main(int argc, char **argv)
{
    int fd, p1p2[2], p2p3[2], pid1, pid2, pid3, n;
    char operatore[20], data[5], path[100], str_n[10];
    DIR *dir;

    if(argc != 2)
    {
        printf("numero argomenti errato\n");
        exit(1);
    }

    if(argv[1][0] != '/')
    {
        printf("errore path non assoluto\n");
        exit(2);
    }

    dir = opendir(argv[1]);
    if(dir == NULL)
    {
        printf("errore directory\n");
        exit(3);
    }

    while(1)
    {
        printf("Inserire operatore: ");
        scanf("%s", operatore);

        printf("Inserire data: ");
        scanf("%s", data);

        printf("Inserire numero di righe: ");
        scanf("%d", &n);

        sprintf(path, "%s/%s.log", argv[1], data);
        fd = open(path, O_RDONLY);
        if(fd < 0)
        {
            printf("errore file inesistente\n");
            continue;
        }
        close(fd);

        if(pipe(p1p2) < 0)
        {
            printf("errore pipe p1p2\n");
            exit(4);
        }
        pid1 = fork();
        if(pid1 < 0)
        {
            printf("errore fork p1\n");
            exit(5);
        }
        if(pid1 == 0)
        {
            close(p1p2[0]);
            close(1);
            dup(p1p2[1]);
            close(p1p2[1]);
            
            execlp("grep", "grep", operatore, path, (char *)0);
            printf("errore execlp grep\n");
            exit(6);
        }

        if(pipe(p2p3) < 0)
        {
            printf("errore pipe p2p3\n");
            exit(7);
        }
        pid2 = fork();
        if(pid2 < 0)
        {
            printf("errore fork p2\n");
            exit(8);
        }
        if(pid2 == 0)
        {
            close(p1p2[1]);
            close(p2p3[0]);
            close(0);
            dup(p1p2[0]);
            close(p1p2[0]);
            close(1);
            dup(p2p3[1]);
            close(p2p3[1]);

            execlp("sort", "sort", "-t", ",", "-nr", (char *)0);
            printf("errore execlp sort\n");
            exit(9);
        }

        close(p1p2[0]);
        close(p1p2[1]);

        pid3 = fork();
        if(pid3 < 0)
        {
            printf("errore fork p3");
            exit(10);
        }
        if(pid3 == 0)
        {
            close(p2p3[1]);
            close(0);
            dup(p2p3[0]);
            close(p2p3[0]);

            sprintf(str_n, "%d", n);
            execlp("head", "head", "-n", str_n, (char *)0);
        }
        
        close(p2p3[0]);
        close(p2p3[1]);
        wait(NULL);
        wait(NULL);
        wait(NULL);
        
    }
}