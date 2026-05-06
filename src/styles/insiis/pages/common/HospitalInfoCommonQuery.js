	function querySuccess(response){
     	var queryListStore=Ext.getCmp("queryList").store;
  		var queryListData=new Array(response.data.length);
  		//var aaz001=document.all.aaz001.value; 
  		for(var i=0;i<response.data.length;i++){
  			queryListData[i]=new Ext.data.Record({});
  			queryListData[i].data.akb020=response.data[i].akb020;
  			queryListData[i].data.aae044=response.data[i].aae044;
  			queryListData[i].data.aka101=response.data[i].aka101;
  			queryListData[i].data.aaz107=response.data[i].aaz107;
  			queryListData[i].data.aaz107=response.data[i].aaz107;
  			queryListData[i].data.akb022=response.data[i].akb022;
  			queryListData[i].data.aae100=response.data[i].aae100;
  		}       			
  		queryListStore.removeAll();
  		queryListStore.add(queryListData);  		
    }   
	
	function cancel(){
		window.returnValue=null;
		window.close();
	}
  


