
	function retrieveOldAgeArchiveInfo(response){
		var aac001=response.aac001;  
		odin.formClear(document.OldAgeArchivesAlter2Form);
		document.all.aac001.value=aac001;
		document.all.eac001.value=response.eac001; 
		//cardfreeze(aac001);
		

		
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
	
	document.all.aaz001s.value=response.data.aaz001;
	document.all.aab001s.value=response.data.aab001;
	document.all.aab004s.value=response.data.aab004;
	document.all.aae135.value=response.data.aae135;
	document.all.aac003.value=response.data.aac003;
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
	
}


	function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}


function save(){
	
	
 	 findaae010();
}
/*
提交数据并保存,审批成功

*/
function doSuccess()
{
	odin.alert("修改成功",other);
	var aac001 = document.all.aac001.value;
	odin.billPrint("JX04210100",""," aac001 "+aac001,true);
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


	function findaae010(){
		var aae010=document.all.aae010.value;
		var aac001=document.all.aac001.value;	
		searchaae010(aae010,aac001,searchSuccess,findaae010Fail);
	
	}
	function findaae010Fail(response){
		odin.showErrorMessage(response);
	
	}
	
	function searchSuccess(){
		odin.submit(document.OldAgeArchivesAlter2Form,doSuccess,doFail);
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

	function getYHLX(){
		var YHLX = document.all.YHLX.value;
		var aac001 = document.all.aac001.value;
		if(YHLX==1003){
			odin.setSelectValue("aae008","");
			document.all.aae010.value="";
		}else if(YHLX==1001){
			odin.setSelectValue("aae008","");
			document.all.aae010.value="";
			sql="select AAE008,AAE010 from KC54 WHERE EAZ050=3 AND AAE100=1 AND AAC001='"+aac001+"' and rownum <= 1 order by eke100 desc";
			query0(sql,query0Success,null);
		}else if(YHLX==1002){
			odin.setSelectValue("aae008","");
			document.all.aae010.value="";
			sql="select AAE008,AAE010 from KC54 WHERE EAZ050=2 AND AAE100=1 AND AAC001='"+aac001+"' and rownum <= 1 order by eke100 desc";
			query0(sql,query0Success,null);
		}
	}
	function query0Success(response){
		//alert('aaa:'+response.data[0][0]);
		odin.setSelectValue("aae008",response.data[0][0]);
		document.all.aae010.value=response.data[0][1];
	}
	
	


function query(){}
function clear(){
	
	odin.reset();
}
function compute(){}

