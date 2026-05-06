var eae020;
if (MDParam.param1=='27'){
	eae020=" in ('27') " ;
}else{
	eae020=" in ('20','24' ,'29') " ;
}


var fileNameSim = "医疗自负证明导出";
	var sheetNameSim ="医疗自负证明导出";
    var querySQLSim = "";
    

function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function doAae031(obj){
	doTime(obj);  
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.ake010beg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}	

    function orgSearch (){
    	
    }
    
    function getOrgInfo(response){
     
    }
    function onQuery(){
		var sql="";
		var sql3="  and c.aaz157 in (select max(aaz157) from ac20ac25 k where aae140='20' and k.aac001=c.aac001 ) ";
    	var sql1=" select a.ekc094 ,decode(nvl(a.ekc206,0),'0','未打印','1','已打印') ekc206,a.aac001 ,b.aac003," +
    			" a.aaz193,b.aae135,d.aab004 ,b.eac001 " +
    			" from kc40 a,ac01 b,ac20ac25 c ,ae10 d " +
    			" where c.aaz001=d.aaz001 and a.aac001=b.aac001 and a.eae020 "+eae020+" and c.aae140='20' and  a.aac001=c.aac001  ";
		if(document.all.aac001.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
			sql=sql+" and a.aac001= "+document.all.aac001.value;
		}
		if(document.all.aae001.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
			alert("请先选择年度");
    	 	return;
		}else{
			sql=sql+" and a.aae001= "+document.all.aae001.value;
		}
		if(document.all.ekc206.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
			sql=sql+" and nvl(a.ekc206,0)= "+document.all.ekc206.value;
		}
		if(document.all.aaz001.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
			sql=sql+" and c.aaz001= "+document.all.aaz001.value;
		}
		if(document.all.ekc094_1.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
			sql=sql+" and a.ekc094>= "+document.all.ekc094_1.value;
		}
		if(document.all.ekc094_2.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
			sql=sql+" and a.ekc094<= "+document.all.ekc094_2.value;
		}
		if(document.all.eac001.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
    	 	sql=sql+" and b.eac001= '"+document.all.eac001.value+"' ";
		}
        var params = {};
	        params.querySQL =sql1+ sql+sql3;
	        querySQLSim= " select aac003 姓名,eac001 社保编码,aae135 身份证号 ,aab004 单位名称,ekc094 年自负医疗费用 " +
	        		" from kc40 a,ac01 b,ac20ac25 c ,ae10 d " +
	        		" where c.aaz001=d.aaz001 and a.aac001=b.aac001 and a.eae020 "+eae020+" and c.aae140='20' and  a.aac001=c.aac001  "+sql+sql3;
        params.sqlType = "SQL";
        odin.loadPageGridWithQueryParams('grid1', params);	
        document.all.sql.value=params.querySQL;
    }
         
         
  function       organization (response){
  		var rs=window.showModalDialog(contextPath+"/pages/common/openCorpInfoCommonQueryAction.do",null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		if(rs){
			 
			document.all.aaz001.value=rs.aaz001; 
			document.all.aab001.value=rs.aab001;
			document.all.aab004.value=rs.aab004;
		//	alert(rs.aab001+rs.aab004);
		//	aab001Change();
		}
  }
    function      save1(){
    	 
    	 if(document.all.aae001.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
    	 	alert("请先选择年度");
    	 	return;
    	 }
    	var store = odin.ext.getCmp('grid1').store;
     	var isCheck = false;
        var  chuan ="";
        var  aaz193=""; 	 
  	  
     	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(i==store.getCount()-1){
  	    	 if(rs.get('check')==true){
  	    	 //	alert(rs.get('aac001'))
  	    	  chuan= chuan+ rs.get('aac001');
  	    	  aaz193= aaz193+ rs.get('aaz193');
  	    	  
  	    	  isCheck=true;
  	    	 }else{
  	    	 	chuan=chuan.substring(0,chuan.length - 1);
  	    	 	aaz193=aaz193.substring(0,aaz193.length - 1);
  	    	 }
  	    	//chuan=chuan+")";
  	    	//	document.all.aab001.value=chuan;
  	    	 
  	    }else{
  	    if(rs.get('check')==true){
  	     // alert( rs.get('aac001'));
  	      chuan= chuan+ rs.get('aac001')+",";
  	       aaz193= aaz193+ rs.get('aaz193')+",";
  	       isCheck=true;
  	    }
  	}
  	}
  	if(isCheck==true){
  		
  	}else{
  		alert("请先选择需要打印的人员");
  		return;
  	}
   
   var  aae001 =document.all.aae001.value;
   if (MDParam.param1=='27'){
   	 	odin.billPrint("JX03010027","","aac001 "+chuan+" aae001 "+aae001,true); 
   	
   }else{
  	odin.billPrint("JX03010007","","aac001 "+chuan+" aae001 "+aae001,true); 
   }
   if(confirm("是否要更新'打印标记' ！")){
   var dto={};
   
   dto.aaz193_a=aaz193;
   save(dto,succ1,null);
   }	
    }
   function succ1(response){
   	alert("更新成功!");
   	onQuery();
   }
          
          
         	function expPersonInfo(){
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
	}
	

