	var aac001;
	var aaz0001;
	function findPersonInfo(response){
	  aac001=response.aac001;
	  document.all.aac001.value = aac001;
	  
	  var eac001=response.eac001;
	 var aac003=response.aac003;
	 var aae135=response.aae135;
	   document.all.eac001.value = eac001;
	    document.all.aac003.value = aac003;
	     document.all.aae135.value = aae135;
      if(aac001!=""){
         findById(aac001,findByIdSuccess,null);      
 	  }
	}
	
	function orgSearch(){
        var rs=OrgIntelligentSearch();
        if(rs!=null && rs.data.aaz001!=null && rs.data.aaz001!=""){
    	   getUnitsInsureInfo(rs);
        }
    }
    
    function getUnitsInsureInfo(response){
    	aaz00001 = response.data.aaz001;
    	document.all.aaz00001.value = aaz00001;
    }
	function clear(){
	  odin.reset();
	}
	function onSave(){
		document.all.auflag.value = MDParam.auflag;
		var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	       if(rs.get('aaz129')==""||rs.get('aaz129')==null){
		  	       	document.all.falg.value = 0;
		  	    }else{
	  	    		document.all.falg.value = 1;
		  	    }
	  	    }
	  	}
		odin.getGridJsonData("grid1");
		odin.getGridJsonData("grid2");
        odin.submit(document.OverallAccountForm,saveSuccess,null);  
		   
	}
	
	function saveSuccess(){
		alert("保存成功！");
		document.all.delFalg.value = 22;
		findById(aac001,findByIdSuccess,null); 
	}
	
	function findByIdSuccess(response){
    	var gridStore=odin.ext.getCmp("grid1").store;
        var grid1Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check = false;
  			grid1Data[i].data.aaz129=(response.data[i])[0];
  			grid1Data[i].data.aab001=(response.data[i])[1];
  			grid1Data[i].data.aab004=(response.data[i])[2];
  			grid1Data[i].data.aae001=(response.data[i])[3];
  			grid1Data[i].data.aac001=(response.data[i])[4];
  			grid1Data[i].data.aaz001=(response.data[i])[5];
  			grid1Data[i].data.aae140=(response.data[i])[6];
  			grid1Data[i].data.aic079=(response.data[i])[7];
  			grid1Data[i].data.aic080=(response.data[i])[8];
  			grid1Data[i].data.aic020=(response.data[i])[9];
  		}  		
  		gridStore.removeAll();
  		gridStore.add(grid1Data);
     }
     
//     function doChange(e){
//		var grid = e.grid;
//	    var value = e.value;
//	    var row = e.row;
//	    var column = e.column;
//	    var rowData = grid.store.getAt(row);
//	    rowData.set('check','1');
//	}
     function afterChange(e){
     	var grid = e.grid;
     	var value = e.value;
     	var row = e.row;
     	var column = e.column;
     	var rowData = grid.store.getAt(row);
     	for(var i=0;i<row;i++){
     		if(rowData.get("aae001")==grid.store.getAt(i).get("aae001")){
     			alert("输入年份不能重复！")
     			rowData.set("aae001","");
     		}
     	}
     	if(rowData.get("aic080")!=""&&rowData.get("aic079")!=""){
     	 rowData.set("aic020",odin.round(rowData.get("aic080")/rowData.get("aic079"),2));
     	}
     }

    function doAdd(){
		odin.addGridRowData('grid1',{check:true,aaz129:'',aab001:'',aab004:'',aae001:'',aac001:'',aaz001:'',aae140:'',aic079:'',aic080:'',aic020:''});
	}
	
	function doRemoveAll(){
		odin.confirm('是否删除选中行？',showResult2,'提示');
	}  
	showResult2 = function(btn){
		if(btn=="ok"){     
    	 doRemoveAll1();
		}         
	}
	
	function doRemoveAll1(){
		document.all.delFalg.value = 2;
		var store = Ext.getCmp('grid1').store;
		var store1 = Ext.getCmp('grid2').store;
		//var store1 = store;
		var grid1Data=new Array();
 		var grid1Data_old=new Array();
 		var grid2Data_old=new Array();
		var i=0;
		var k=0;
		while(i<store.data.length){
			if(store.data.itemAt(i).get('check')==false||store.data.itemAt(i).get('check')==null){
				grid1Data[i]=new Ext.data.Record({});
		  		grid1Data[i].data.check=false;
		  		grid1Data[i].data.aaz129=store.data.itemAt(i).get('aaz129');
		  		grid1Data[i].data.aab001=store.data.itemAt(i).get('aab001');
		  		grid1Data[i].data.aab004=store.data.itemAt(i).get('aab004');
		  		grid1Data[i].data.aae001=store.data.itemAt(i).get('aae001');
	  			grid1Data[i].data.aac001=store.data.itemAt(i).get('aac001');
	  			grid1Data[i].data.aaz001=store.data.itemAt(i).get('aaz001');
	  			grid1Data[i].data.aae140=store.data.itemAt(i).get('aae140');
	  			grid1Data[i].data.aic079=store.data.itemAt(i).get('aic079');
	  			grid1Data[i].data.aic080=store.data.itemAt(i).get('aic080');
	  	        grid1Data[i].data.aic020=store.data.itemAt(i).get('aic020');
	  			i++;
			}else if(store.data.itemAt(i).get('check')!=null){
				 grid1Data_old[k]=new Ext.data.Record({});
		  		 grid1Data_old[k].data.check=true;
		  		 grid1Data_old[k].data.aaz129=store.data.itemAt(i).get('aaz129');
		  		 grid1Data_old[k].data.aab001=store.data.itemAt(i).get('aab001');
		  		 grid1Data_old[k].data.aab004=store.data.itemAt(i).get('aab004');
		  		 grid1Data_old[k].data.aae001=store.data.itemAt(i).get('aae001');
	  			 grid1Data_old[k].data.aac001=store.data.itemAt(i).get('aac001');
	  			 grid1Data_old[k].data.aaz001=store.data.itemAt(i).get('aaz001');
	  			 grid1Data_old[k].data.aae140=store.data.itemAt(i).get('aae140');
	  			 grid1Data_old[k].data.aic079=store.data.itemAt(i).get('aic079');
	  			 grid1Data_old[k].data.aic080=store.data.itemAt(i).get('aic080');
	  	         grid1Data_old[k].data.aic020=store.data.itemAt(i).get('aic020');
	  	         store.remove(store.data.itemAt(i));		        
  			     k++;
			}
		}
		store.removeAll();
	  	store.add(grid1Data);
	  	store1.add(grid1Data_old);  	
	}


