function save(){}
function clear(){}
function setinfo(response){

}
function compute(){}
function query(){}


function select1(response){
	document.all.aac001.value=response.aac001;
	setValue();
}
function setValue(){ 
	var flag=document.all.flag.value;
	var aac001=document.all.aac001.value;
	var aae002a=(document.all.aae002a.value).replace(/-/g,"");
	var aae002b=(document.all.aae002b.value).replace(/-/g,"");
	var aab301=document.all.aab301.value;
	var sql1="select rownum nump ,a.* from (select a.aaz002,a.aac001,c.eac001,c.aac003,aac077,d.dysj,a.aae013 from ic04fb a,ic04 b,ac01 c,(select aaz002s,max(aae036) dysj from ylprint group by aaz002s) d where a.aac001=c.aac001 and a.aaz002=d.aaz002s(+) and a.aac079=b.aac079 and a.eac075=b.eac075 and a.eac075='1' ";
	if(aae002a!=null&&aae002a!=''&&aae002a!='undefined'){
		sql1=sql1+" and to_char(a.aae036,'yyyymmdd')>="+aae002a;
	}
	if(aae002b!=null&&aae002b!=''&&aae002b!='undefined'){
		sql1=sql1+" and to_char(a.aae036,'yyyymmdd')<="+aae002b;
	}
	if(aac001!=null&&aac001!=''&&aac001!='undefined'){
		sql1=sql1+" and a.aac001 ="+aac001;
	}
	if(flag!=null&&flag!=''&&flag!='undefined'){
		if(flag==0){
			sql1=sql1+" and not exists(select 1 from ylprint where aaz002s=a.aaz002)";
		}else if(flag==1){
			sql1=sql1+" and exists(select 1 from ylprint where aaz002s=a.aaz002)";
		}else{
			
		}
	}
	if(aab301!=null&&aab301!=''&&aab301!='undefined'){
		sql1=sql1+" and exists (SELECT 1 FROM ac20 e,ae10 g WHERE aae140='10' and e.aaz001=g.aaz001 and g.aab301='"+aab301+"' and a.aac001=e.aac001)"
	}
		sql1=sql1+" and a.aaz002 not in (select aaz002 from ae02 where aaa121 in ('A15929','X20023','A20089','A20224')) order by a.aae036) a";
//	testPrint();
//odin.alert(sql1);
	odin.loadPageGridWithQueryParams("list1",{querySQL:sql1,sqlType:"SQL"});
	
}

function opsenoToRollbackUrl(nump){
//aac001,eie001,aaz002,aic162,eic071,eic020,eic072
return "<input type='button' value='打印' onclick='print("+nump+")'/>"
}
function print(nump){
	var aa=odin.ext.getCmp('list1').store.data.itemAt(nump-1);
	
	document.all.aaz002.value=aa.get("aaz002");
	document.all.aac001.value=aa.get("aac001");
	document.all.aac077.value=aa.get("aac077");
	document.all.eac001.value=aa.get("eac001");
	document.all.aac003.value=aa.get("aac003");
	document.all.aae013.value=aa.get("aae013");
	odin.submit(ZhuanYForm,saveSuccess,failfun);
	setPrint(aa.get("aac001"),aa.get("aac077"),aa.get("aae013"));
}
function setPrint(aac001,aac077,aae013){ 
	odin.billPrint("JX04210006",''," aac001 "+aac001+" aac077 "+aac077+" aae011 "+aae011+" aae013 "+aae013,false); 
	}
function selePrint(){
	var gridItemStore=Ext.getCmp("list1").store;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('isselect')){
 			nump=gridItemStore.data.itemAt(i).get('nump');
 			print(nump);
 		  }
		}
    odin.reset();
}
function seleAll(){
	var gridItemStore=Ext.getCmp("list1").store;
	var count=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('isselect')==true)
 			count=count+1;
		}
	if(count==gridItemStore.data.length){
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list1').store.data.itemAt(i).set('isselect',false);
			}
		}else {
		for(var i=0;i<gridItemStore.data.length;i++){
			  odin.ext.getCmp('list1').store.data.itemAt(i).set('isselect',true);
			 }
			}
}


function saveSuccess(response){
//	     var aaz002=document.all.aaz002.value;
//	     var aac001=document.all.aac001.value;
//	     var eac165=document.all.eac165.value;
//		setPrint(aaz002,aac001,eac165);
}


function failfun(response){
	//odin.reset();
}

