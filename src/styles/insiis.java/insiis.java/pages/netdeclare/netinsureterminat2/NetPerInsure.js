	var obj = window.dialogArguments;
	var aaz001;
	var aae135;
	Ext.onReady(function(){
	  aaz001 = obj.aaz001;
	  aae135= obj.aae135;
	  getRegInfo(aaz001,aae135,getRegInfoSucc,null);
	});
	
	
     function getRegInfoSucc(response){
     	var gridStore=odin.ext.getCmp("grid2").store;
        var grid1Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.aae140=response.data[i].AAE140;
  			grid1Data[i].data.aaz289=response.data[i].AAA042;
  			grid1Data[i].data.aac030 = response.data[i].AAC030;
  		}  		
  		gridStore.removeAll();
  		gridStore.add(grid1Data);
     }

