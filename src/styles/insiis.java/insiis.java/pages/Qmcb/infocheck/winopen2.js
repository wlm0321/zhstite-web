function sel1(){
var aab001=document.all.aab001.value;
var aaz001=document.all.aaz001.value;
sql="select b.aae140, b.aaa027, b.aae030, b.aab051, (select count(distinct d.aac001) from ac02 c, ac20ac25 d where c.aaz159=d.Aaz159 and d.Aaz001 = "+aaz001+" and d.aae140 = b.aae140 and c.aac008 = '1' and d.aac031='3')zdrs, (select count(distinct d.aac001) from ac02 c, ac20ac25 d where c.aaz159=d.Aaz159 and d.Aaz001 = "+aaz001+" and d.aae140 = b.aae140 and d.aac031 = '1')zcrs,(select count(distinct e.aac001) from ac60 e where e.aaz001 = "+aaz001+" and e.aae116='0' and e.eae003=b.aae140)dyxsrs,(select count(distinct d.aac001) from ac02 c, ac20ac25 d where c.aaz159=d.Aaz159 and d.Aaz001 = "+aaz001+" and d.aae140 = b.aae140 and c.aac008='4' )stop1 from ab02 b where b.aaz001="+aaz001+" group by b.aae140, b.aaa027, b.aae030, b.aab051";
 querySQL=sql;
 odin.loadPageGridWithQueryParams("list1",{querySQL:querySQL,sqlType:"SQL"});
}
function sel2(){
var aab001=document.all.aab001.value;
var aaz001=document.all.aaz001.value;
var aae135=document.all.aae135a.value;
var aae140=document.all.aae140a.value;
var aac003=document.all.aac003a.value;
sql="select a.aae135 aae135a,a.aac003 aac003a,a.aac004 aac004a,a.aac012 aac012a,c.aae140 aae140a,c.Aaa027 aaa027a,c.Aae030 aae030a,c.aac031 aac031a from ac01 a,ac20ac25 c where a.aac001=c.aac001 and c.aaz001='"+aaz001+"'";
if(aae135!=null&&aae135!=''){
sql=sql+" and a.aae135='"+aae135+"'";
}
if(aac003!=null&&aac003!=''){
sql=sql+" and a.aac003='"+aac003+"'";
}
if(aae140!=null&&aae140!=''){
sql=sql+" and c.aae140='"+aae140+"'";
}
querySQL=sql;
 odin.loadPageGridWithQueryParams("list2",{querySQL:querySQL,sqlType:"SQL"});
}
function sel3(){
var aab001=document.all.aab001.value;
var aaz001=document.all.aaz001.value;
var aae135=document.all.aae135b.value;
var aic161=document.all.aic161b.value;
var aac003=document.all.aac003b.value;
sql="select a.aae135 aae135b,a.aac003 aac003b,a.aac004 aac004b,b.aae140 aae140b,b.aic161 aic161b,b.aic162 aic162b,b.eae035 eae035b,b.aae200 aae200b,b.aae201 aae201b,b.aic164 aic164b from ac01 a, ic10 b ,ac60 c where b.aac001 = c.aac001 and a.aac001 = c.aac001 and c.aae116 ='0' and b.aae199="+aaz001;
//sql="select a.aae135 aae135a,a.aac003 aac003a,a.aac004 aac004a,a.aac012 aac012a,c.aae140 aae140a,c.Aaa027 aaa027a,c.Aae030 aae030a,c.aac031 aac031a from ac01 a,ab01 b,ac20ac25 c where a.aac001=c.aac001 and b.aaz001=c.aaz001 and b.aab001='"+aab001+"'";
if(aae135!=null&&aae135!=''){
sql=sql+" and a.aae135='"+aae135+"'";
}
if(aac003!=null&&aac003!=''){
sql=sql+" and a.aac003='"+aac003+"'";
}
if(aic161!=null&&aic161!=''){
sql=sql+" and b.aic161='"+aic161+"'";
}
querySQL=sql;
 odin.loadPageGridWithQueryParams("list3",{querySQL:querySQL,sqlType:"SQL"});
}
function save(){
}
function clear(){}
function compute(){
}
function query(){
}


