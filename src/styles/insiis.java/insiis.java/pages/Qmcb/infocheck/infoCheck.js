/*function sele(){
alert("111");
 var aae147e=document.all.aae147e.value;
 var aae147b=document.all.aae148b.value;
 var aae145 =document.all.aae145.value;
	if(aae145==null||aae145==""){
		infoCheck3(147b,147e,checksucc,checkfail);
	}else if(aae147e!=null&&aae147e!=""&&aae147b!=null&aae147b!=""){
		infoCheck6(aae145,aae147b,aae147e,checksucc,checkfail);
	}else infoCheck5(aae145,checksucc,checkfail);
}
function checksucc(response){
var AlertQueryLst=response.data;
			var gridItemStore=Ext.getCmp("list").store;
			var itemData = new Array(AlertQueryLst.length);	
			for(var i=0;i<AlertQueryLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.aac003 = AlertQueryLst[i].aac003;
				itemData[i].data.aae144 = AlertQueryLst[i].aae144;
				itemData[i].data.eaj001 = AlertQueryLst[i].aae145;
				itemData[i].data.aae147 = AlertQueryLst[i].aae147;
				itemData[i].data.aae148 = AlertQueryLst[i].aae148;
				itemData[i].data.aae149 = AlertQueryLst[i].aae149;
				itemData[i].data.aae150 = AlertQueryLst[i].aae150;			
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
}
function checkfail(){
alert("查询失败")
}
function sele(){

	var aae147e=document.all.aae147e.value;
 var aae147b=document.all.aae147b.value;
 var aae145 =document.all.aae145.value;
 if(aae145==null||aae145==""){

		infoCheck3(aae147b,aae147e,checkSucc,null);
	}else if(aae147e!=null&&aae147e!=""&&aae147b!=null&aae147b!=""){
	alert("33");
		infoCheck6(aae145,aae147b,aae147e,checkSucc,null);
	}else infoCheck5(aae145,checkSucc,null);
}
function checkSucc(response){
		var AlertQueryLst=response.data;
			var gridItemStore=Ext.getCmp("list").store;
			var itemData = new Array(AlertQueryLst.length);	
			for(var i=0;i<AlertQueryLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.aac003 = AlertQueryLst[i].aac003;
				itemData[i].data.aae144 = AlertQueryLst[i].aae144;
				itemData[i].data.eaj001 = AlertQueryLst[i].aae145;
				itemData[i].data.aae147 = AlertQueryLst[i].aae147;
				itemData[i].data.aae148 = AlertQueryLst[i].aae148;
				itemData[i].data.aae149 = AlertQueryLst[i].aae149;
				itemData[i].data.aae150 = AlertQueryLst[i].aae150;			
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
}*/
/*
function ss(){
var aae147e=document.all.aae147e.value;
 var aae147b=document.all.aae147b.value;
 var aae145 =document.all.aae145.value;
 sql="select case when a.aae145 in ('6010', '6011', '6111', '6310', '6311', '6312') then (select aab004 from Ae10 where aaz001 = to_number(substr(a.aac001, 10, length(a.aac001))) and rownum=1 ) when substr(a.aac001, 1, 9) = '330499101' then (select aac003 from ac01 where aac001 = to_number(substr(a.aac001, 10, length(a.aac001))) and rownum=1) else (select aac003";
 sql2=" from ac01 where UPPER(AAE135) = a.aac001 and rownum=1)end aac003,a.aae144,a.aae145 eaj001,a.aae147,a.aae148,a.aae149,a.aae150 from qmcb_trade a where 1 = 1";
 if(aae145!=null&&aae145!="")
 sql2=sql2+" and aae145='"+aae145+"'";
 if(aae147e!=null&&aae147e!=""&&aae147b!=null&&aae147b!="")
 sql2=sql2+" and aae147 between to_date('"+aae147b+" 00:00:00','yyyy-mm-dd hh24:mi:ss') and to_date('"+aae147e+" 23:59:59','yyyy-mm-dd hh24:mi:ss')";
 querySQL=sql+sql2+") d where d.aac is not null";
 odin.loadPageGridWithQueryParams("list1",{querySQL:querySQL,sqlType:"SQL"});
}*/
function sel1(){
var aae147e=document.all.aae147e.value;
 var aae147b=document.all.aae147b.value;
 var aae145 =document.all.aae145.value;
 var kwlx =document.all.kwlx.value;
 var aac001 =document.all.aac001.value;
 var aae135 =document.all.aae135.value;
  sql="select substr(d.aac, 0, instr(d.aac, ',') - 1) aac003,substr(d.aac,instr(d.aac, ',') + 1, instr(d.aac, ',', 1, 2) - instr(d.aac, ',')-1) aae135,substr(d.aac, instr(d.aac, ',', 1, 2) + 1,instr(d.aac, ',', 1, 3)-instr(d.aac, ',', 1, 2)-1) aac004,substr(d.aac, instr(d.aac, ',', 1, 3) + 1, length(d.aac)) eac001,d.aae144,d.eaj001,d.aae147,d.aae148,d.aae149,d.aae150 from (select case when substr(a.aac001, 1, 9) = '330499101' then(select aac003 || ',' || aae135 || ',' || aac004||','||aae005||'、'||eac101 from ac01 where aac001 =to_number(substr(a.aac001, 10, length(a.aac001))) and rownum = 1) else (select aac003 || ',' || aae135 || ',' || aac004||','||aae005||'、'||eac101 from ac01 where UPPER(AAE135) = a.aac001 and rownum = 1) end aac,a.aae144,a.aae145 eaj001,a.aae147,a.aae148,a.aae149,a.aae150 from qmcb_trade a where 1 = 1";
 //sql="select substr(d.aac,0,instr(d.aac,',')-1) aac003,substr(d.aac,instr(d.aac,',')+1,instr(d.aac,',',1,2)-5) aae135,substr(d.aac,instr(d.aac,',',1,2)+1,length(d.aac))aac004,d.aae144,d.eaj001,d.aae147,d.aae148,d.aae149,d.aae150 from (select case when substr(a.aac001, 1, 9) = '330499101' then (select aac003||','||aae135||','||aac004 from ac01 where aac001 = to_number(substr(a.aac001, 10, length(a.aac001))) and rownum=1) else (select aac003||','||aae135||','||aac004 from ac01 where UPPER(AAE135) = a.aac001 and rownum=1)end aac,a.aae144,a.aae145 eaj001,a.aae147,a.aae148,a.aae149,a.aae150 from qmcb_trade a where 1 = 1";
 if(aae145!=null&&aae145!="")
    sql=sql+" and aae145='"+aae145+"'";
 if(aae147e!=null&&aae147e!=""&&aae147b!=null&&aae147b!="")
 	sql=sql+" and aae147 between to_date('"+aae147b+" 00:00:00','yyyy-mm-dd hh24:mi:ss') and to_date('"+aae147e+" 23:59:59','yyyy-mm-dd hh24:mi:ss')";
 if(kwlx!=null&&kwlx!='')
 	sql=sql+" and aae148='"+kwlx+"'";
 if(aae135!=null&&aae135!='')
 	sql=sql+" and aac001 in('"+aae135+"','330499101"+aac001+"')";
 querySQL=sql+") d where d.aac is not null";

 odin.loadPageGridWithQueryParams("list1",{querySQL:querySQL,sqlType:"SQL"});
}
function setInfo(response){
	document.all.aae135.value=response.aae135;
	document.all.aac001.value=response.aac001;
	sql="select substr(d.aac, 0, instr(d.aac, ',') - 1) aac003,substr(d.aac,instr(d.aac, ',') + 1, instr(d.aac, ',', 1, 2) - instr(d.aac, ',')-1) aae135,substr(d.aac, instr(d.aac, ',', 1, 2) + 1,instr(d.aac, ',', 1, 3)-instr(d.aac, ',', 1, 2)-1) aac004,substr(d.aac, instr(d.aac, ',', 1, 3) + 1, length(d.aac)) eac001,d.aae144,d.eaj001,d.aae147,d.aae148,d.aae149,d.aae150 from (select case when substr(a.aac001, 1, 9) = '330499101' then(select aac003 || ',' || aae135 || ',' || aac004||','||aae005||'、'||eac101 from ac01 where aac001 =to_number(substr(a.aac001, 10, length(a.aac001))) and rownum = 1) else (select aac003 || ',' || aae135 || ',' || aac004||','||aae005||'、'||eac101 from ac01 where UPPER(AAE135) = a.aac001 and rownum = 1) end aac,a.aae144,a.aae145 eaj001,a.aae147,a.aae148,a.aae149,a.aae150 from qmcb_trade a where 1 = 1";
//	sql="select substr(d.aac,0,instr(d.aac,',')-1) aac003,substr(d.aac,instr(d.aac,',')+1,instr(d.aac,',',1,2)-5) aae135,substr(d.aac,instr(d.aac,',',1,2)+1,length(d.aac))aac004,d.aae144,d.eaj001,d.aae147,d.aae148,d.aae149,d.aae150 from (select case when substr(a.aac001, 1, 9) = '330499101' then (select aac003||','||aae135||','||aac004 from ac01 where aac001 = to_number(substr(a.aac001, 10, length(a.aac001))) and rownum=1) else (select aac003||','||aae135||','||aac004 from ac01 where UPPER(AAE135) = a.aac001 and rownum=1)end aac,a.aae144,a.aae145 eaj001,a.aae147,a.aae148,a.aae149,a.aae150 from qmcb_trade a where 1 = 1";
    sql=sql+" and aac001 in('"+response.aae135+"','330499101"+response.aac001+"')";
    querySQL=sql+") d where d.aac is not null";
    odin.loadPageGridWithQueryParams("list1",{querySQL:querySQL,sqlType:"SQL"});
}
function sel2(){
var aae147e=document.all.aae147ea.value;
 var aae147b=document.all.aae147ba.value;
 var aae145 =document.all.aae145a.value;
 var kwlx =document.all.kwlxa.value;
 var aaz001 =document.all.aaz001.value;
// var aae135 =document.all.aae135.value;
//此处aaz001和aab001与数据库相反
 sql="select substr(d.aac, 0, instr(d.aac, ',') - 1) aab004,substr(d.aac, instr(d.aac, ',') + 1, instr(d.aac, ',',1,2)-instr(d.aac, ',',1,1)-1) aaz001,substr(d.aac,instr(d.aac, ',',1,2) + 1,instr(d.aac, ',', 1, 3) - instr(d.aac, ',', 1, 2) - 1) aab019,substr(d.aac, instr(d.aac, ',', 1, 3) + 1, instr(d.aac, ',', 1, 4) - instr(d.aac, ',', 1, 3) - 1) aab001, substr(d.aac, instr(d.aac, ',', 1, 4) + 1, length(d.aac) - instr(d.aac, ',', 1, 4)) eac001,d.aae144,d.eaj001,d.aae147,d.aae148,d.aae149,d.aae150 from (select case when substr(a.aac001, 1, 9) = '330499101' then (select x.aab004 || ',' || y.aab001|| ','|| y.aab019 ||','||x.aaz001||','||x.aae005||'、'||x.eac101 from Ae10 x, ab01 y where x.aaz001 = y.aaz001 and x.aaz001 =to_number(substr(a.aac001, 10, length(a.aac001))) and rownum = 1) end aac,a.aae144,a.aae145 eaj001,a.aae147,a.aae148,a.aae149,a.aae150 from qmcb_trade a where 1 = 1";
 //sql="select substr(d.aac,0,instr(d.aac,',')-1) aab004,substr(d.aac,instr(d.aac,',')+1,length(d.aac)) aaz001,d.aae144,d.eaj001,d.aae147,d.aae148,d.aae149,d.aae150  from (select case when substr(a.aac001, 1, 9) = '330499101' then (select x.aab004||','||y.aab001 from Ae10 x,ab01 y where x.aaz001=y.aaz001 and x.aaz001 = to_number(substr(a.aac001, 10, length(a.aac001))) and rownum=1 )end aac,a.aae144,a.aae145 eaj001,a.aae147,a.aae148,a.aae149,a.aae150 from qmcb_trade a where 1 = 1 ";
 if(aae145!=null&&aae145!="")
    sql=sql+" and aae145='"+aae145+"'";
 if(aae147e!=null&&aae147e!=""&&aae147b!=null&&aae147b!="")
 	sql=sql+" and aae147 between to_date('"+aae147b+" 00:00:00','yyyy-mm-dd hh24:mi:ss') and to_date('"+aae147e+" 23:59:59','yyyy-mm-dd hh24:mi:ss')";
 if(kwlx!=null&&kwlx!='')
 	sql=sql+" and aae148='"+kwlx+"'";
 if(aaz001!=null&&aaz001!='')
 	sql=sql+" and aac001 in('330499101"+aaz001+"')";
 querySQL=sql+") d where d.aac is not null"; 

 odin.loadPageGridWithQueryParams("list2",{querySQL:querySQL,sqlType:"SQL"});
}
function setinfo2(response){
	document.all.aaz001.value=response.date.aaz001;
}
function showwin(grid,rowIndex,event){
var ds=grid.store.data;
	var row= rowIndex;
test=grid.store.data.itemAt(rowIndex);
var rs=window.showModalDialog(contextPath+"/pages/Qmcb/infocheck/winopen.jsp?",test,"help:no;status:no;dialogWidth:50;dialogHeight:18");
}
function showwin2(grid,rowIndex,event){
var ds=grid.store.data;
	var row= rowIndex;
test=grid.store.data.itemAt(rowIndex);
var rs=window.showModalDialog(contextPath+"/pages/Qmcb/infocheck/winopen2.jsp?",test,"help:no;status:no;dialogWidth:60;dialogHeight:35");
}
function save(){
}
function clear(){}
function compute(){
}
function query(){
}

