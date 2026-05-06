	var aaz001;
	var cae005;
	var cae001;
	function getComAlterInfos(){	
	    //var aab001 = document.all.aab001.value;
	    var cae005 = document.all.cae005.value;
	   	 	getPersonAlterInfo(cae005,getPersonAlterInfoSucc,null);
	}
	function nanhuInfo(){
		var cae005 = document.all.cae005.value;
		getPersonAlterInfo2(cae005,'330402',getPersonAlterInfoSucc,null);
	}
	function xiuzhouInfo(){
		var cae005 = document.all.cae005.value;
		getPersonAlterInfo2(cae005,'330411',getPersonAlterInfoSucc,null);
	}
	function onSave(){
		document.all.falg.value="1";
		var store = odin.ext.getCmp('grid1').store;
		odin.getGridJsonData('grid1');
        odin.submit(document.NetPerAlterForm,saveSuccess,null); 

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
        odin.submit(document.NetPerAlterForm,fail,null); 
	}
	function saveSuccess(){
		alert("审核成功！");
		//saveToNet(cae001,suss,null);
	}
	function fail(){
		alert("审核不通过！");
	}
	
	function suss(){
	}
	function clear(){
		odin.reset();
	}
	
	
     
     function getPersonAlterInfoSucc(response){
		var gridStore=odin.ext.getCmp("grid1").store;
        var grid1Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=true;
  			grid1Data[i].data.cae001=(response.data[i])[0];
  			cae001=(response.data[i])[0];
  			grid1Data[i].data.cae003=(response.data[i])[1];
  			grid1Data[i].data.cae0005=(response.data[i])[2];
  			grid1Data[i].data.aac003=(response.data[i])[3];
  			grid1Data[i].data.aae005 = (response.data[i])[4];
  			grid1Data[i].data.aae006 = (response.data[i])[5];
  			grid1Data[i].data.aac001 = (response.data[i])[6];
  			grid1Data[i].data.aae007=(response.data[i])[7];
  			grid1Data[i].data.aae008=(response.data[i])[8];
  			grid1Data[i].data.aae009=(response.data[i])[9];
  			grid1Data[i].data.cae009="";
  		}  		
  		gridStore.removeAll();
  		gridStore.add(grid1Data);
     }

