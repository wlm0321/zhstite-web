function checkRetrieAdminAudit(response){
	var aac001=response.aac001;
    var aac003=response.aac003;	
    var eac001=response.eac001;	
    var aae135=response.aae135;	
    document.all.aac001.value=aac001;
    document.all.aac003.value=aac003;
    document.all.eac001.value=eac001;
    document.all.aae135.value=aae135;
} 

//	function doQuery(){	
//	    var aac001 = document.all.aac001.value;
//	   
//	    if(aac001==null){
//	    	aac001="";
//	    }
//	    Query(aac001,getOrganizationInfoSucc,null);
//	}
	
	
function doQuery(){
	  var aac001 = document.all.aac001.value;
	  var sql=" select akc058,aac001,aac003,aae135,aae030,aae031,aae100,aae011,to_char(aae036,'yyyy-mm-dd hh24:mi:ss') aae036,aae013 from kc58 where 1=1 ";
	  if(aac001!=null&&aac001!=""){
			sql += " and aac001='"+aac001+"'";
		}
	  var params = {};
	  params.querySQL = sql ;
	  params.sqlType = "SQL";
	  odin.loadPageGridWithQueryParams('grid1', params);
    }
	
	function doDel(){	
	    var akc058 = document.all.akc058.value;
	    
	    document.all.flag.value="1";
	    document.all.digest.value="撤销";
	    if(akc058==null){
	    	alert("请先选择数据，再进行操作");
	    }
	    odin.submit(document.DeadpeoplemgmtForm,chexiaoSuccess,null,null); 	
	}
	
  function doUpdate(){	
	    var akc058 = document.all.akc058.value;
	    
	    document.all.digest.value="修改";
	    if(akc058==null){
	    	alert("请先选择数据，再进行更新");
	    }else{
	    	odin.submit(document.DeadpeoplemgmtForm,saveSuccess,null,null); 		
	    }
	}
	
 function saveSuccess(){
		alert("审核成功！");
		odin.reset();
	}
	
function chexiaoSuccess(){
		alert("撤销成功！");
		odin.reset();
	}
	
	function getOrganizationInfoSucc(response){
		var gridStore=odin.ext.getCmp("grid1").store;
        var grid2Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			grid2Data[i]=new Ext.data.Record({});
  			grid2Data[i].data.akc058 = (response.data[i])[0];
  			grid2Data[i].data.aac001 = (response.data[i])[1];
  			grid2Data[i].data.aac003 = (response.data[i])[2];
  			grid2Data[i].data.aae135 = (response.data[i])[3];
  			grid2Data[i].data.aae030 = (response.data[i])[4];
  			grid2Data[i].data.aae031 = (response.data[i])[5];
  			grid2Data[i].data.aae100 = (response.data[i])[6];
  			grid2Data[i].data.aae011 = (response.data[i])[7];
  			grid2Data[i].data.aae036 = (response.data[i])[8];
  			grid2Data[i].data.aae013 = (response.data[i])[9];
  		}  		
  		gridStore.removeAll();
  		gridStore.add(grid2Data);

	}
	
function doDbClick(grid1,rowIndex,event){
	    var aae013=grid1.store.getAt(rowIndex).get("aae013");
	    var aae031=grid1.store.getAt(rowIndex).get("aae031");
	    var aae100=grid1.store.getAt(rowIndex).get("aae100");
	    document.all.aac003.value=grid1.store.getAt(rowIndex).get("aac003");
	    document.all.aae135.value=grid1.store.getAt(rowIndex).get("aae135");
		document.all.akc058.value=grid1.store.getAt(rowIndex).get("akc058");
		document.all.aae030.value=grid1.store.getAt(rowIndex).get("aae030");
		if(aae031!=""&&aae031!=null){
		 document.all.aae031.value=grid1.store.getAt(rowIndex).get("aae031");
		}
		odin.setSelectValue("aae100",aae100);
		if(aae013!=""&&aae013!=null){
		 document.all.aae013.value=grid1.store.getAt(rowIndex).get("aae013");
		}
	}
	




