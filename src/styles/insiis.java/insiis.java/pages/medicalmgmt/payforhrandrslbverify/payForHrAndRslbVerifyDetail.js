function succ(response){
	var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			 
  		 
  	      
  	     	grid1Data[i].data.elc007=response.data[i][0];
            grid1Data[i].data.eac001=response.data[i][1];	
  		  
  		 
  			grid1Data[i].data.aac003=response.data[i][2];	
  		 
  		
  			 
  		 
  				grid1Data[i].data.aab004=response.data[i][3];
  			 
  		
  			 
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  
	
}

