	var aae036;
	function getComAlterInfos(){	
	    //var aab001 = document.all.aab001.value;
	    
	    var aae036 = document.all.aae036.value;
	   	getPersonAlterInfo(aae036,getPersonAlterInfoSucc,null);
	}
	
	function save(){
		document.all.falg.value="1";
		//var store = odin.ext.getCmp('grid1').store;
		odin.getGridJsonData('grid1');
        odin.submit(document.birthindustrytcdeclareForm,saveSuccess,null); 

	}
	function saveFail(){
		document.all.falg.value="2";
		odin.getGridJsonData('grid1');
        odin.submit(document.birthindustrytcdeclareForm,fail,null); 
	}
	function saveSuccess(){
		alert("审核成功！");
		odin.reset();
		//saveToNet(cae001,suss,null);
	}
	function fail(){
		alert("审核不通过！");
		odin.reset();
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
  			grid1Data[i].data.aae111=(response.data[i])[0];
  			grid1Data[i].data.aae006=(response.data[i])[1];
  			grid1Data[i].data.aab004a=(response.data[i])[2];
  			grid1Data[i].data.eae281=(response.data[i])[3];
  			grid1Data[i].data.eae283 = (response.data[i])[4];
  			grid1Data[i].data.eac09001 = (response.data[i])[5];
  			grid1Data[i].data.aae18001 = (response.data[i])[6];
  			grid1Data[i].data.eac09002 = (response.data[i])[7];
  			grid1Data[i].data.aae18002 = (response.data[i])[8];
  			grid1Data[i].data.eac09003 = (response.data[i])[9];
  			grid1Data[i].data.aae18003 = (response.data[i])[10];
  			grid1Data[i].data.eac09004 = (response.data[i])[11];
  			grid1Data[i].data.aae18004 = (response.data[i])[12];
  			grid1Data[i].data.eac09005 = (response.data[i])[13];
  			grid1Data[i].data.aae18005 = (response.data[i])[14];
  			grid1Data[i].data.eac09006 = (response.data[i])[15];
  			grid1Data[i].data.aae18006 = (response.data[i])[16];
  			grid1Data[i].data.eac09007 = (response.data[i])[17];
  			grid1Data[i].data.aae18007 = (response.data[i])[18];
  			grid1Data[i].data.eac09008 = (response.data[i])[19];
  			grid1Data[i].data.aae18008 = (response.data[i])[20];
  			grid1Data[i].data.eac09009 = (response.data[i])[21];
  			grid1Data[i].data.aae18009 = (response.data[i])[22];
  			grid1Data[i].data.eac09010 = (response.data[i])[23];
  			grid1Data[i].data.aae18010 = (response.data[i])[24];
  			grid1Data[i].data.eac09011 = (response.data[i])[25];
  			grid1Data[i].data.aae18011 = (response.data[i])[26];
  			grid1Data[i].data.eac09012 = (response.data[i])[27];
  			grid1Data[i].data.aae18012 = (response.data[i])[28];
  		}  		
  		gridStore.removeAll();
  		gridStore.add(grid1Data);
     }

