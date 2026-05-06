function save(){}
function clear(){}
function setinfo(response){

}
function eab009Change(){
		var eab009 = document.all.eab009.value;
		if(eab009 == null || eab009 == ""){
    		return; 
    	}
		filter="aaa105='"+eab009+"'";
		odin.loadDataForSelectStore('eab030','EAB030',null,filter);
		odin.setSelectValue("eab030","");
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
	var sql1="select rownum nump ,a.* from (select a.opseno,b.dysj,ac01.aac003,ac01.eac001,'嘉兴' ycbd,ic03.aae004,ic03.AAE013,ic03.aac076,ic03.aac077,ic03.aac079,a.aae036,decode(a.functionid,'4028c7be170fd54801170ff6cfda0004','非部平台','498be9538147d50e53aa601446997478','部平台') bz,IC03.aaz002,IC03.aac001,IC03.eac165 ";
		sql1=sql1+" from sbds_userlog a,ac01 ac01,ic03 ic03,(select aaz002s,max(aae036) dysj from ylprint group by aaz002s) b where a.aac001=ac01.aac001 and ic03.aaz002 = b.aaz002s(+) and ic03.aac001=ac01.aac001 and ic03.eac071 in('2','3','7','8') and a.functionid in('4028c7be170fd54801170ff6cfda0004','498be9538147d50e53aa601446997478') and a.eae024='0' ";
	if(aae002a!=null&&aae002a!=''&&aae002a!='undefined'){
		sql1=sql1+" and to_char(a.aae036,'yyyymmdd')>="+aae002a;
	}
	if(aae002b!=null&&aae002b!=''&&aae002b!='undefined'){
		sql1=sql1+" and to_char(a.aae036,'yyyymmdd')<="+aae002b;
	}
	if(aac001!=null&&aac001!=''&&aac001!='undefined'){
		sql1=sql1+" and ic03.aac001 ="+aac001;
	}
	if(flag!=null&&flag!=''&&flag!='undefined'){
		if(flag==0){
			sql1=sql1+" and not exists(select 1 from ylprint where aaz002s=ic03.aaz002)";
		}else if(flag==1){
			sql1=sql1+" and exists(select 1 from ylprint where aaz002s=ic03.aaz002)";
		}else{
			
		}
	}
	
	if(aab301!=null&&aab301!=''&&aac001!='aab301'){
		sql1=sql1+" and a.aae011 in (SELECT GH FROM ZYGHB WHERE aab301='"+aab301+"')  ";
		
	}
		sql1=sql1+" and a.opseno not in (select opseno from sbds_userlog where functionid in (select functionid from sysfunction where parent='8ad282646e34700b016e3472c8ae0002')) order by ic03.aac076) a";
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
	document.all.eac165.value=aa.get("eac165");
	document.all.eac001.value=aa.get("eac001");
	document.all.aac003.value=aa.get("aac003");
	odin.submit(ZhuanYForm,saveSuccess,failfun);
	setPrint(aa.get("aaz002"),aa.get("aac001"),aa.get("eac165"));
}
function setPrint(aaz002,aac001,eac165){
	
	odin.billPrint("JX04210015","","aaz002 "+aaz002+" aac001 "+aac001+" eac165 "+eac165,false);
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

