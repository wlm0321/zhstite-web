function onQuery(){
	if(document.all.aae001.value==""){
       alert("年度不能为空！");
       return false;   
    }
	if(document.all.aae135.value==""){
		if(document.all.aic162.value==""&&document.all.aab019.value==""&&document.all.akc021.value==""&&document.all.aac008.value==""){
	    	alert("'身份证' 或者 '退休时间'、'单位性质'、'人员性质'、'参保状态'等不能为空");
	    	return false;
    	}
		if(document.all.aic162.value==""||document.all.aab019.value==""||document.all.akc021.value==""||document.all.aac008.value==""){
    		alert("退休时间、单位性质、人员性质、参保状态等需要同时选择");
	    	return false;
    	}
	}
	var querySQL="select 'false' \"check\",f_getybnd(sysdate) aae001,d.aac001 aac001,d.eac001 eac001, d.aac003 aac003, d.aae135 aae135, d.aac004 aac004,e.akc021 akc021,a.aac008 aac008,c.aab019 aab019,f.aic162 aic162 from Ac02 a, Ac20 b, Ab01 c, Ac01 d, Kc51 e,Ic10 f  where a.aaz159 = b.aaz159 and a.aac001 = b.aac001 and b.aaz001 = c.aaz001 and a.aac001 = d.aac001 and a.aac001 = e.aac001 and a.aac001 = f.aac001 and f.aae140 in ('10','11','20') and (c.aab019 in ('10', '60', '90', '91', '94', '95') or c.aaz001 = 72570211)  and e.akc021 in ('20', '21', '22') and a.aae140 = '20' and a.eac070 in ('2','4') and b.aac031 = '4' and e.eae020 = '20' and not exists(select 1 from kct2 where aac001=a.aac001) and a.aac008 = '"+document.all.aac008.value+"'";
	if (document.all.aae135.value) {
		querySQL = querySQL + " and d.aae135 = '" + document.all.aae135.value + "'";
	}
	if (document.all.aic162.value) {
		querySQL = querySQL + " and to_char(f.aic162,'yyyymmdd') <= '" + document.all.aic162.value + "'";
	}
	if (document.all.aab019.value) {
		querySQL = querySQL + " and c.aab019 = '" + document.all.aab019.value + "'";
	}
	if (document.all.akc021.value) {
		querySQL = querySQL + "  and e.akc021 = '" + document.all.akc021.value + "'";
	}
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
//	var aae001=document.all.aae001.value;
//	var aae135=document.all.aae135.value;
//	var aic162=document.all.aic162.value;
//	var aab019=document.all.aab019.value;
//	var akc021=document.all.akc021.value;
//	var aac008=document.all.aac008.value;
//	var qemDTO = {};
//	qemDTO.aae001=document.all.aae001.value;
//	qemDTO.aae135=document.all.aae135.value;
//	qemDTO.aic162=document.all.aic162.value;
//	qemDTO.aab019=document.all.aab019.value;
//	qemDTO.akc021=document.all.akc021.value;
//	qemDTO.aac008=document.all.aac008.value;
//	queryTjList(qemDTO,queryListSuccess,null);
}
function queryListSuccess(response){
	Ext.getCmp("grid1").store.removeAll();
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check = false;
//		grid1Data[i].data.aae001=(response.data[i]).aae001;
//		grid1Data[i].data.aac001=(response.data[i]).aac001;
//		grid1Data[i].data.eac001=(response.data[i]).eac001;
//		grid1Data[i].data.aac003=(response.data[i]).aac003;
//		grid1Data[i].data.aae135=(response.data[i]).aae135;
//		grid1Data[i].data.aac004=(response.data[i]).aac004;
//		grid1Data[i].data.akc021=(response.data[i]).akc021;
//		grid1Data[i].data.aac008=(response.data[i]).aac008;
//		grid1Data[i].data.aab019 = (response.data[i]).aab019;
//		grid1Data[i].data.aic162 = (response.data[i]).aic162;
		grid1Data[i].data.aae001=(response.data[i])[0];
		grid1Data[i].data.aac001=(response.data[i])[1];
		grid1Data[i].data.eac001=(response.data[i])[2];
		grid1Data[i].data.aac003=(response.data[i])[3];
		grid1Data[i].data.aae135=(response.data[i])[4];
		grid1Data[i].data.aac004=(response.data[i])[5];
		grid1Data[i].data.akc021=(response.data[i])[6];
		grid1Data[i].data.aac008=(response.data[i])[7];
		grid1Data[i].data.aab019 = (response.data[i])[8];
		grid1Data[i].data.aic162 = (response.data[i])[9];
  	}  		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}
function save(){
	if(document.all.ekz044.value==""){
       alert("体检定额不能为空！");
       return false;   
    }
    var store = odin.ext.getCmp('grid1').store;
	var isCheck = false;
	for (i = 0; i < store.getCount(); i++) {
		var rs = store.getAt(i);
		if (rs.get('check') == true) {
			isCheck = true;
		}
	}
	if (isCheck == false) {
		alert("请选择数据");
	} else {
		odin.getCheckGridToJsonData("grid1"); 	
		odin.submit(document.PhyExamApplyForm,saveSuccess,null);
	}
	
}
function saveSuccess(){
	alert("申请成功！");
//	var aac001='';
//	var aae001='';
//	var store = odin.ext.getCmp('grid1').store;
//	var isCheck = false;
//	for (i = 0; i < store.getCount(); i++) {
//		var rs = store.getAt(i);
//		if (rs.get('check') == true) {
//			aac001=aac001+",'"+rs.get('aac001')+"'";
//			aae001=aae001+",'"+rs.get('aae001')+"'";
//		}
//	}
//	odin.billPrint("YW03010025","","AAC001 "+aac001+" AAE001 "+aae001,true);
	
}

