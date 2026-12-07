### 需要修改排序字段，否则无法排序，排序对内存有消耗

```genericsql
PUT http://192.168.1.5:9200/information/_settings
{ 
  "max_result_window" : 200000000
} 

PUT http://192.168.1.5:9200/msg/_settings
{ 
  "max_result_window" : 200000000
} 
```