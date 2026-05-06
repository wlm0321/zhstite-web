	var obj = window.dialogArguments;
	var cae001;
	Ext.onReady(function(){
	  cae001 = obj.cae001;
	  getRegInfo(cae001,getRegInfoSucc,null);
	});
	
	
     function getRegInfoSucc(response){
     	var gridStore=odin.ext.getCmp("grid2").store;
        var grid1Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.cae001=response.data[i].CAE001;
  			grid1Data[i].data.aae140=response.data[i].AAE140;
  			grid1Data[i].data.aaa042=response.data[i].AAA042;
  			grid1Data[i].data.aac030 = response.data[i].AAC030;
  			grid1Data[i].data.eaz037 = response.data[i].EAZ037;
  			grid1Data[i].data.azz001 = response.data[i].AZZ001;
  		}  		
  		gridStore.removeAll();
  		gridStore.add(grid1Data);
     }

