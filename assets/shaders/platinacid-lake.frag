#define HIGHP

//shades of platinacid
#define S1 vec3(220.0, 176.0, 111.0) / 255.0
#define S2 vec3(191.0, 151.0, 81.0) / 255.0
#define NSCALE 100.0 / 2.0

uniform sampler2D u_texture;
uniform sampler2D u_noise;

uniform vec2 u_campos;
uniform vec2 u_resolution;
uniform float u_time;

varying vec2 v_texCoords;

void main(){
    vec2 c = v_texCoords.xy;
    vec2 coords = vec2(c.x * u_resolution.x + u_campos.x, c.y * u_resolution.y + u_campos.y);

    float btime = u_time / 10000.0;
    //float grid = (sin(coords.x * 1.5) * sin(coords.y * 1.5) + 1)/40;
    //float grid = (sin(3.67 * 3.67 * sin(coords.x/3.67) * sin(coords.y/3.67)) + 1) / 30; //nanobot tile
    //float grid = (sin(2 * 2 * sin(coords.x/2) * sin(coords.y/2)) + 1) / 50; //jumbled checkerboard
    //float grid = abs(sin(coords.x) + cos(coords.y) + sin(coords.y) * cos(coords.x))/ 10; // icy sharp, REMEMBER TO SQUARE
    float grid = (abs(coords.x/4 - floor(coords.x/4 + 0.5))  + abs(coords.y/4 - floor(coords.y/4 + 0.5)))/30;
    float noise = grid + (texture2D(u_noise, (coords) / NSCALE + vec2(btime) * vec2(-0.2, 0.8)).r + texture2D(u_noise, (coords) / NSCALE + vec2(btime * 1.1) * vec2(0.8, -1.0)).r) / 2.0;
    vec4 color = texture2D(u_texture, c);

    if(noise < 0.475){
        color.rgb = S1;
    }else if (noise < 0.55){
        color.rgb = S2;
    }
    gl_FragColor = color;
}