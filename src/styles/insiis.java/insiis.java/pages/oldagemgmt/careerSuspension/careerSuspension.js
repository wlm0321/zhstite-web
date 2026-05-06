function getUnitsInsureInfo(response){
 document.all.aaz001f.value=response.data.aaz001;
 var sql="select b.eac001 eac001,b.aac003,b.aae135,'' aae042,sum(c.aae019) aae019,d.aic161,d.eac152,b.aac001,d.eic073 from ac60 a, ac01 b, ac61 c, ic10 d, aa17 f";
 sql=sql+" where a.aac001 = b.aac001 and d.aae140 = '11' and c.aac001 = a.aac001 and d.aac001 = a.aac001 and c.aaa036 = f.aaa036 " +
 		" and d.aic161 <> '10' and d.eac152 <> '1' and a.eae003 = f.eae003 and a.eae003 = '11' and a.AAE116 = '0' and (aae042 is null or aae042>=to_number(to_char(sysdate,'yyyymm'))) ";
 sql=sql+" and f.eae003 ='11' and a.aaz001 = "+response.data.aaz001+" group by d.aic161,b.eac001,b.aac001,b.aac003,b.aae135,d.aic161,d.eac152,d.eic073";
 //odin.alert(sql);
 odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"})	
 setValue();
}
function time(){
	var data=SysParam.opym;
	document.all.ztny.value=SysParam.sysdate.format('Y-m-d');
	setztnyz();
//	document.all.systimes.value=SysParam.sysdate.format('Y-m-d');
}
function setztnyz(){
	var ztny=document.all.ztny.value;
	seleYWQ(ztny.replace(/-/g,""),seleYWQSucc,null);
//	document.all.ztnyz.value=ztny.replace(/-/g,"").substring(0,6);
}
function seleYWQSucc(response){
	document.all.ztnyz.value=response.data;
	setValue();
}
function setValue(){
    var ztrs=0;
    var tfje=0;
    var wtrs=0;
    var wtfje=0;
    var ztny=document.all.ztnyz.value;
	var gridItemStore=Ext.getCmp("grid1").store;
	for(var i=0;i<gridItemStore.data.length;i++){
	if(gridItemStore.data.itemAt(i).get('isselect')==true){
		ztrs=ztrs+1;
		tfje=tfje+parseFloat(gridItemStore.data.itemAt(i).get('aae019'));
		}
	else{
		wtrs=wtrs+1;
		wtfje=wtfje+parseFloat(gridItemStore.data.itemAt(i).get('aae019'));
		}	
	odin.ext.getCmp('grid1').store.data.itemAt(i).set('aae042',ztny);
	 if(gridItemStore.data.itemAt(i).get('isselect')==true){
	  	    odin.ext.getCmp('grid1').store.data.itemAt(i).set('isselect',true);
	  	       }else odin.ext.getCmp('grid1').store.data.itemAt(i).set('isselect',false);
	}
	document.all.ztrs.value=ztrs;
	document.all.tfje.value=tfje.toFixed(2);
	document.all.wtrs.value=wtrs;
	document.all.wtfje.value=wtfje.toFixed(2);
}
function orgSearch(){
}
function save(){
var store = odin.ext.getCmp('grid1').store;
		odin.getGridJsonData('grid1');
		var isCheck = false;
		setValue();
	/*	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('isselect')==true){
	  	    odin.ext.getCmp('grid1').store.data.itemAt(i).set('isselect',true);
	  	       }else odin.ext.getCmp('grid1').store.data.itemAt(i).set('isselect',false);
	  	    }*/
	odin.submit(document.CareerSuspensionForm,saveSuccess,null);
}
function saveSuccess(){
alert("保存成功");
odin.reset();
}
function clear(){
}
function query(){
}
function compute(){
}
function seleAll(){
	var gridItemStore=Ext.getCmp("grid1").store;
	var count=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('isselect')==true)
 			count=count+1;
		}
	if(count==gridItemStore.data.length){
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('grid1').store.data.itemAt(i).set('isselect',false);
			}
		}else {
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('grid1').store.data.itemAt(i).set('isselect',true);
			}
			}
}

