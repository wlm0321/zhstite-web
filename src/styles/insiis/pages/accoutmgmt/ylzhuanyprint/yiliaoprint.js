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
	var sql1="select rownum nump, a.* from (select a.opseno,b.dysj,ac01.aac003,ac01.eac001,'嘉兴' ycbd,kc05.aae004,kc05.AAE013,kc05.aac076,kc05.aac077,kc05.aac079,a.aae036,kc05.aaz002,kc05.aac001 ";
		sql1=sql1+" from sbds_userlog a,ac01 ac01,kc05 kc05, (select aaz002s, max(aae036) dysj from ylprint group by aaz002s) b where a.aac001 = ac01.aac001 and kc05.aac001 = ac01.aac001 and kc05.eac071 in ('2', '3', '7', '8') and kc05.aaz002 = b.aaz002s(+) and a.functionid in ('4028c7be170fd54801170ff277ea0003') and a.eae024 = '0' ";
	if(aae002a!=null&&aae002a!=''&&aae002a!='undefined'){
		sql1=sql1+" and to_char(a.aae036,'yyyymmdd')>="+aae002a;
	}
	if(aae002b!=null&&aae002b!=''&&aae002b!='undefined'){
		sql1=sql1+" and to_char(a.aae036,'yyyymmdd')<="+aae002b;
	}
	if(aac001!=null&&aac001!=''&&aac001!='undefined'){
		sql1=sql1+" and kc05.aac001 ="+aac001;
	}
	if(flag!=null&&flag!=''&&flag!='undefined'){
		if(flag==0){
			sql1=sql1+" and not exists(select 1 from ylprint where aaz002s=kc05.aaz002)";
		}else if(flag==1){
			sql1=sql1+" and exists(select 1 from ylprint where aaz002s=kc05.aaz002)";
		}else{
			
		}
	}
	
	if(aab301!=null&&aab301!=''&&aac001!='aab301'){
		sql1=sql1+" and a.AAE011 in (SELECT gh FROM YLZYGHB WHERE aab301='"+aab301+"')  ";
		
		
	}
		sql1=sql1+" and a.opseno not in (select opseno from sbds_userlog where functionid in (select functionid from sysfunction where parent='8ad282646e34700b016e3472c8ae0002')) order by kc05.aac076) a";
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
	document.all.eac001.value=aa.get("eac001");
	document.all.aac003.value=aa.get("aac003");
	odin.submit(YlZhuanYForm,saveSuccess,failfun);
	setPrint(aa.get("aaz002"),aa.get("aac001"));
}
function setPrint(aaz002,aac001){
	odin.billPrint("JX0101000B","","aaz002 "+aaz002,false);
    odin.billPrint("JX1107220A","","aaz002 "+aaz002+" aac001 "+aac001,false);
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
//		setPrint(aaz002,aac001);
}


function failfun(response){
	//odin.reset();
}

