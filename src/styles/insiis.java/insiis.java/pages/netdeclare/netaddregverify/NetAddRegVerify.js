	var aab001;
	var cae005;
	var aac001;
	var cae001;
	function findPersonInfo(response){
	  aac001=response.aac001;
//	  document.all.aac001.value = aac001;
//	  
//	  var eac001=response.eac001;
//	 var aac003=response.aac003;
//	 var aae135=response.aae135;
//	   document.all.eac001.value = eac001;
//	    document.all.aac003.value = aac003;
//	     document.all.aae135.value = aae135;
      if(aac001!=""&&aac001!=null){
      	var cae005="";
      	getAddRegInfo(aac001,cae005,getAddRegInfoSucc,null);
      }
     
	}
	//////////////////////智能获取单位信息/////////////////////////////////
	function orgSearch(){
	    var rs=OrgIntelligentSearch();
	   	getOrgInfo(rs);
	}
	function getOrgInfo(rs)
	{
		var aaz001=rs.data.aaz001;
		var aab030=rs.data.aab030;
		aab001 = aaz001;
	}
	function getInfo(){	
	    var cae005 = document.all.cae005.value;
	    if(aac001==null){
	    	aac001="";
	    }
	    if(cae005==null){
	    	cae005="";
	    }
	    getAddRegInfo(aac001,cae005,getAddRegInfoSucc,null);
	}
	function onSave(){
		document.all.falg.value="1";
		var store = odin.ext.getCmp('grid1').store;
		odin.getGridJsonData('grid1');
        odin.submit(document.NetAddRegForm,saveSuccess,null); 
    }
    
	function saveFail(){
		document.all.falg.value="2";
		var store = odin.ext.getCmp('grid1').store;
		var isCheck = false;
		for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	       if(rs.get('cae009')==""||rs.get('cae009')==null){
		  	       	alert("请在备注里输入审核不通过原因！");
		  	       	return;
		  	    }
	  	    }
	  	}
		odin.getGridJsonData('grid1');
        odin.submit(document.NetAddRegForm,fail,null); 
	}
	
	function saveSuccess(){
		alert("审核成功！");
		//saveToNet(cae001,suss,null);
	}
	function fail(){
		alert("审核不通过！")
	}
	function suss(){
	}
	function clear(){
		odin.reset();
	}
	
	function doDbClick(grid1,rowIndex,event){
		var obj ={};
		obj.cae001 = grid1.store.getAt(rowIndex).get("cae001");
		var rs=window.showModalDialog(contextPath+"/pages/netdeclare/netaddregverify/NetAddReg.jsp",obj,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
	}
	
	
	function getAddRegInfoSucc(response){
		var gridStore=odin.ext.getCmp("grid1").store;
        var grid1Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=true;
  			grid1Data[i].data.cae001=(response.data[i])[0];
  			cae001 = (response.data[i])[0];
  			grid1Data[i].data.cae003=(response.data[i])[1];
  			grid1Data[i].data.cae0005=(response.data[i])[2];
  			grid1Data[i].data.eac001 = (response.data[i])[4];
  			grid1Data[i].data.aac001 = (response.data[i])[3];
  			grid1Data[i].data.aac002 = (response.data[i])[5];
  			grid1Data[i].data.aac003 = (response.data[i])[6];
  			
  			grid1Data[i].data.aab001 = (response.data[i])[7];
  			grid1Data[i].data.aae160 = (response.data[i])[8];
  			grid1Data[i].data.aae035 = (response.data[i])[9];
  			grid1Data[i].data.aac039 = (response.data[i])[10];
  			
  		}  		
  		gridStore.removeAll();
  		gridStore.add(grid1Data);
     }
     
     

