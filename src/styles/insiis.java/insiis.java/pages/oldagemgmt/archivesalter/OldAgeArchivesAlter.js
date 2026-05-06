
	function retrieveOldAgeArchiveInfo(response){
		var aac001=response.aac001;  
		odin.formClear(document.OldAgeArchivesAlterForm);
		document.all.aac001.value=aac001;
		 
		cardfreeze(aac001);
		

		
		if(aac001!=""){ 
			retrieveOldAgeArchive(aac001,retrieveOldAgeArchiveSuccess,doFail);
		}
	} 	
	
function	cardfreeze(aac001){
	 
	var params = {};
		params.querySQL = " select * from ae07 where  aae100='1' and aac001="+aac001;
		params.sqlType = "SQL";
	var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	var data = odin.ext.decode(req.responseText).data.data;   
	if(data!=null&&data.length>0){
		alert("该人员账号已被限制更改。");
		document.all('aae010').readOnly = true;
	    odin. setComboReadOnly ('aae008',true);
		   
		
		 
	}else{
		document.all('aae010').readOnly = false;
	    odin. setComboReadOnly ('aae008',false);
	}
	
}

function retrieveOldAgeArchiveSuccess(response){
	
	document.all.aaz001.value=response.data.aaz001;
	document.all.aab001.value=response.data.aab001;
	document.all.aab004.value=response.data.aab004;
	
	document.all.aaz001s.value=response.data.aaz001;
	document.all.aab001s.value=response.data.aab001;
	document.all.aab004s.value=response.data.aab004;
	
	document.all.aic334s.value=response.data.aic334s;
	odin.setSelectValue("aic161",response.data.aic161);
	if(!(response.data.aic162==null||response.data.aic162=="")){
		document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);
	}
	document.all.aae200.value=response.data.aae200;
	document.all.aae200y.value = parseInt(parseInt(response.data.aae200)/12);
	document.all.aae200m.value = parseInt(response.data.aae200)%12;
	
	document.all.aae201.value=response.data.aae201;
	document.all.aae201y.value = parseInt(parseInt(response.data.aae201)/12);
	document.all.aae201m.value = parseInt(response.data.aae201)%12;
	
	document.all.eic022.value=response.data.eic022;
	document.all.eic022y.value = parseInt(parseInt(response.data.eic022)/12);
	document.all.eic022m.value = parseInt(response.data.eic022)%12;
	
	odin.setSelectValue("aaa154",response.data.aaa154);
	document.all.aac054s.value=response.data.aac054s;
	
	odin.setSelectValue("aac019",response.data.aac019);
	document.all.eac065.value=response.data.eac065;
	document.all.eac065y.value = parseInt(parseInt(response.data.eac065)/12);
	document.all.eac065m.value = parseInt(response.data.eac065)%12;
	
	document.all.aae204.value=response.data.aae204;
	document.all.aae204y.value = parseInt(parseInt(response.data.aae204)/12);
	document.all.aae204m.value = parseInt(response.data.aae204)%12;
	
	odin.setSelectValue("aaa152",response.data.aaa152);
	document.all.aac022.value=response.data.aac022;
	document.all.aac022y.value = parseInt(parseInt(response.data.aac022)/12);
	document.all.aac022m.value = parseInt(response.data.aac022)%12;
	
	document.all.aae203.value=response.data.aae203;
	document.all.aae203y.value = parseInt(parseInt(response.data.aae203)/12);
	document.all.aae203m.value = parseInt(response.data.aae203)%12;
	
	document.all.eic097.value=response.data.eic097;
	document.all.eic097y.value = parseInt(parseInt(response.data.eic097)/12);
	document.all.eic097m.value = parseInt(response.data.eic097)%12;
	
	
	odin.setSelectValue("eic024",response.data.eic024);
	odin.setSelectValue("eic025",response.data.eic025);
	
	odin.setSelectValue("eic028",response.data.eic028);
	
	odin.setSelectValue("aac014",response.data.aac014);
	odin.setSelectValue("eic026",response.data.eic026);
	
	odin.setSelectValue("aac020",response.data.aac020);
	
	odin.setSelectValue("eic035",response.data.eic035);
	
	odin.setSelectValue("eic036",response.data.eic036);
	
	document.all.eae007.value=response.data.eae007;
	odin.setSelectValue("aae008",response.data.aae008); 
	document.all.aae010.value=response.data.aae010;
	document.all.eaz049.value=response.data.eaz049;
	
	document.all.aae005.value=response.data.aae005;
	document.all.aae006.value=response.data.aae006;
	document.all.aae007.value=response.data.aae007;
	odin.setSelectValue("eab009",response.data.eab009); 
	odin.setSelectValue("eab030",response.data.eab030); 
	
	document.all.aae013.value=response.data.aae013;
	document.all.aaa005.value=response.data.aaa005;
	
	odin.setSelectValue("eic095",response.data.eic095); 
	if(response.data.eic095!=null && response.data.eic095!=""  
	       && (response.data.eic095==0 || response.data.eic095=="0")){
		document.all.aae010.readOnly=true;
	}
	odin.setSelectValue("tda001",response.data.tda001);
	odin.setSelectValue("tda002",response.data.tda002);
	
	if(response.data.aaa005==0 || response.data.aaa005=="0"){
		
		document.all.aab001.readOnly=true;   //单位编码
		
		odin.setDateReadOnly("aic334s",true); 
		document.all.aic334s.readOnly=true; //档案记载出生年月
		
		odin.setComboReadOnly("aic161",true);
		odin.ext.getCmp("aic161_combo").setEditable(false);
		
		odin.setDateReadOnly("aic162",true);
		document.all.aic162.readOnly=true;//离退休日期
		
		odin.setDateReadOnly("eae007",true); 
		document.all.eae007.readOnly=true; //享受开始年月
		
		document.all.eic022y.readOnly=true;//累积缴费年限
		document.all.eic022m.readOnly=true;  
		
		document.all.aae200y.readOnly=true;// 视同缴费年限
		document.all.aae200m.readOnly=true;   
		
		document.all.aae201y.readOnly=true;//实际缴费年限
		document.all.aae201m.readOnly=true;    
		
		odin.setComboReadOnly("aac019",true);	
		odin.ext.getCmp("aac019_combo").setEditable(false); //特殊工种
		
		document.all.eac065y.readOnly=true;
		document.all.eac065m.readOnly=true;//年限
		
		document.all.aae204y.readOnly=true;
		document.all.aae204m.readOnly=true;//折算年限
		
		odin.setComboReadOnly("aaa152",true);	
		odin.ext.getCmp("aaa152_combo").setEditable(false); //军转级别
		
		document.all.aac022y.readOnly=true;
		document.all.aac022m.readOnly=true;//军龄
		
		document.all.aae203y.readOnly=true;
		document.all.aae203m.readOnly=true;//军龄折算年限
		
		odin.setComboReadOnly("eic024",true);
		odin.ext.getCmp("eic024_combo").setEditable(false);
		
		odin.setComboReadOnly("eic025",true);
		odin.ext.getCmp("eic025_combo").setEditable(false);
		
		odin.setComboReadOnly("eic028",true);
		odin.ext.getCmp("eic028_combo").setEditable(false);
		
		odin.setComboReadOnly("aaa154",true);
		odin.ext.getCmp("aaa154_combo").setEditable(false); //荣誉级别
				
		odin.setDateReadOnly("aac054s",true);
		document.all.aac054s.readOnly=true;//荣誉时间
				
	
		
		odin.setComboReadOnly("aac020",true);
		odin.ext.getCmp("aac020_combo").setEditable(false);	
			
				
				
				
		odin.setComboReadOnly("aac014",true);
		odin.ext.getCmp("aac014_combo").setEditable(false);
		
		
		
		odin.setComboReadOnly("eic026",true);
		odin.ext.getCmp("eic026_combo").setEditable(false);
		
		
		
		
		odin.setComboReadOnly("eic035",true);
		odin.ext.getCmp("eic035_combo").setEditable(false);
		
		odin.setComboReadOnly("eic036",true);
		odin.ext.getCmp("eic036_combo").setEditable(false);
		
	} 
}


	function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}


function save(){
	
	var aae200y = document.all.aae200y.value;
	var aae200m = document.all.aae200m.value;
	if(aae200y != null && aae200y != "" && aae200m != null && aae200m != ""){
    	var aae200 = parseInt(aae200y)*12 + parseInt(aae200m);
    	document.all.aae200.value = aae200;
    }
    if((aae200y == null || aae200y == "") && aae200m != null && aae200m != ""){
    	var aae200 = parseInt(aae200m);
    	document.all.aae200.value = aae200;
    }
    
    var aae201y = document.all.aae201y.value;
	var aae201m = document.all.aae201m.value;
	if(aae201y != null && aae201y != "" && aae201m != null && aae201m != ""){
    	var aae201 = parseInt(aae201y)*12 + parseInt(aae201m);
    	document.all.aae201.value = aae201;
    }
    if((aae201y == null || aae201y == "") && aae201m != null && aae201m != ""){
    	var aae201 = parseInt(aae201m);
    	document.all.aae201.value = aae201;
    }
	
	var aac022y = document.all.aac022y.value;
	var aac022m = document.all.aac022m.value;
	if(aac022y != null && aac022y != "" && aac022m != null && aac022m != ""){
    	var aac022 = parseInt(aac022y)*12 + parseInt(aac022m);
    	document.all.aac022.value = aac022;
    }
    if((aac022y == null || aac022y == "") && aac022m != null && aac022m != ""){
    	var aac022 = parseInt(aac022m);
    	document.all.aac022.value = aac022;
    }
	
	var aae203y = document.all.aae203y.value;
	var aae203m = document.all.aae203m.value;
	if(aae203y != null && aae203y != "" && aae203m != null && aae203m != ""){
    	var aae203 = parseInt(aae203y)*12 + parseInt(aae203m);
    	document.all.aae203.value = aae203;
    }
    if((aae203y == null || aae203y == "") && aae203m != null && aae203m != ""){
    	var aae203 = parseInt(aae203m);
    	document.all.aae203.value = aae203;
    }
    
    var eac065y = document.all.eac065y.value;
	var eac065m = document.all.eac065m.value;
	if(eac065y != null && eac065y != "" && eac065m != null && eac065m != ""){
    	var eac065 = parseInt(eac065y)*12 + parseInt(eac065m);
    	document.all.eac065.value = eac065;
    }
    if((eac065y == null || eac065y == "") && eac065m != null && eac065m != ""){
    	var eac065 = parseInt(eac065m);
    	document.all.eac065.value = eac065;
    }
    
    var aae204y = document.all.aae204y.value;
	var aae204m = document.all.aae204m.value;
	if(aae204y != null && aae204y != "" && aae204m != null && aae204m != ""){
    	var aae204 = parseInt(aae204y)*12 + parseInt(aae204m);
    	document.all.aae204.value = aae204;
    }
    if((aae204y == null || aae204y == "") && aae204m != null && aae204m != ""){
    	var aae204 = parseInt(aae204m);
    	document.all.aae204.value = aae204;
    }
    
	
	var eic022y = document.all.eic022y.value;
	var eic022m = document.all.eic022m.value;
	if(eic022y != null && eic022y != "" && eic022m != null && eic022m != ""){
    	var eic022 = parseInt(eic022y)*12 + parseInt(eic022m);
    	document.all.eic022.value = eic022;
    }
    if((eic022y == null || eic022y == "") && eic022m != null && eic022m != ""){
    	var eic022 = parseInt(eic022m);
    	document.all.eic022.value = eic022;
    }
    
    var eic097y = document.all.eic097y.value;
	var eic097m = document.all.eic097m.value;
	if(eic097y != null && eic097y != "" && eic097m != null && eic097m != ""){
    	var eic097 = parseInt(eic097y)*12 + parseInt(eic097m);
    	document.all.eic097.value = eic097;
    }
    if((eic097y == null || eic097y == "") && eic097m != null && eic097m != ""){
    	var eic097 = parseInt(eic097m);
    	document.all.eic097.value = eic097;
    }
	
 	 findaae010();
}
/*
提交数据并保存,审批成功

*/
function doSuccess()
{
	odin.alert("修改成功",other);
	
}
function other(){
	odin.reset();
}


/*
刷新
*/
function refresh()
{
	odin.reset();
}
//function aac021Date(obj){
//	var aac021=document.all.aac021.value;
//	if(controlDate(obj,aac021.length)==false){
//		document.all.aac021.value="";
//	}
//	
//}
function aic162Date(obj){
	var aic162=document.all.aic162.value;
	if(controlDate(obj,aic162.length)==false){
		document.all.aic162.value="";
	}
	
}

function aac054Date(obj){
	var aac054=document.all.aac054s.value;
	if(controlDate(obj,aac054.length)==false){
		document.all.aac054s.value="";
	}
}
	function findaae010(){
		var aae010=document.all.aae010.value;
		var aac001=document.all.aac001.value;	
		searchaae010(aae010,aac001,searchSuccess,findaae010Fail);
	
	}
	function findaae010Fail(response){
		odin.showErrorMessage(response);
	
	}
	
	function searchSuccess(){
		odin.submit(document.OldAgeArchivesAlterForm,doSuccess,doFail);
	}






function doChange(response){	
    document.all.aaz001.value=response.data.aaz001; 
   	
   	var aaa005 = document.all.aaa005.value;
    if(aaa005=="0" || aaa005==0){
    	document.all.aaz001.value=document.all.aaz001s.value;
		document.all.aab001.value=document.all.aab001s.value;
		document.all.aab004.value=document.all.aab004s.value;
    }
       	
} 

	function aic334sDate(obj){
		var aic334s=document.all.aic334s.value;
		if(controlDate(obj,aic334s.length)==false){
			document.all.aic334s.value="";
			return;
		}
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
	
	function doChange(response){	
    	document.all.aaz001.value=response.data.aaz001; 
   	
   		//var aaa005 = document.all.aaa005.value;
    	//if(aaa005=="0" || aaa005==0){
    		document.all.aaz001.value=document.all.aaz001s.value;
			document.all.eab001.value=document.all.eab001s.value;
			document.all.aae044.value=document.all.aae044s.value;
    	//} 	
	} 	

	function eic097yChange(){
		var eic097y = document.all.eic097y.value;
		if(eic097y == null || eic097y == ""){
    		return; 
    	}
    	document.all.eic022y.value=parseInt(eic097y)+parseInt(document.all.eic022y.value);
	}
	
	function eic097mChange(){
		var eic097m = document.all.eic097m.value;
		if(eic097m == null || eic097m == ""){
    		return; 
    	}
    	var eic022m = parseInt(eic097m)+parseInt(document.all.eic022m.value);
    	if(eic022m >= 12){
    		document.all.eic022y.value=parseInt(1)+parseInt(document.all.eic022y.value);
    		document.all.eic022m.value=parseInt(eic022m)-parseInt(12);
    	}else{
    		document.all.eic022m.value=eic022m;
    	}
    	
	}


function query(){}
function clear(){
	
	odin.reset();
}
function compute(){}

