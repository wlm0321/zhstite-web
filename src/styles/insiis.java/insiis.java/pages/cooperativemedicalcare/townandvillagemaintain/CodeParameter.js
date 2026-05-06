	  
	var selectedRow = null;
	var selectedRow2 = null;
	var selectedRow3 = null;
	var canSave = false;
	var canDo = false;
	var list1aaa102 = null;
	var list2aaa102 = null;
	
	var deleteData = new Array(); 
	var num = 0;
	
	Ext.onReady(function(){
		loadBasicMessage(succfun,failfun);		
	});
	
	function succfun(response){
		var benefitListStore=Ext.getCmp("list1").store;
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record(response.data[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);	
	}
	
	function failfun(response){
		odin.showErrorMessage(response);
	}  
	  
    function doReset(){
    	odin.reset();
    }
      
    function doReady(e){
    	var grid = e.grid;
		var row = e.row;
		e.cancel = true; 
		if(selectedRow != row){
			selectedRow = row;
			var rowData = grid.store.getAt(row);
			var aaa100 = "EAC130";
			var aaa102 = rowData.get('aaa102');
			list1aaa102 = null;
			list1aaa102 = aaa102;
			loadParameterMessage(aaa100,aaa102,loadParameterSucc,loadParameterFail);
		}
	}
	
    function loadParameterSucc(response){
    	var benefitListStore=Ext.getCmp("list2").store;
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record(response.data[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		selectedRow2 = null;
  		canDo = true;
    }
    
    function loadParameterFail(response){
    	odin.showErrorMessage(response);
    }
    
    
    //第二个grid的方法
    function doAdd2(){
    	if(!canDo){
    		alert("请先在“代码表”中选定一项！");
    		return;	
    	}
     	var benefitListStore=Ext.getCmp("list1").store;
		//var aaa100 = benefitListStore.data.itemAt(selectedRow).get('aaa100');
    	odin.addGridRowData('list2',{aaa100:'EAC130',aaa102:'',aaa103:'',aaa105:list1aaa102,aae100:'1',aaa104:'1',aaz093:-1,flag:1});
   		canSave = true;
    }
    
    function doAdd3(){
    	if(!canDo){
    		alert("请先在“代码表”中选定一项！");
    		return;	
    	}
     	var benefitListStore=Ext.getCmp("list2").store;
		//var aaa100 = benefitListStore.data.itemAt(selectedRow).get('aaa100');
    	odin.addGridRowData('list3',{aaa100:'EAC131',aaa102:'',aaa103:'',aaa105:list2aaa102,aae100:'1',aaa104:'1',aaz093:-1,flag:1});
   		canSave = true;
    }
    
//    function doReady2(e){
//	var grid = e.grid;
//		var row = e.row;
//		e.cancel = true; 
//		if(selectedRow != row){
//			selectedRow = row;
//			var rowData = grid.store.getAt(row);
//			var aaa100 = "EAC131";
//			var aaa102 = rowData.get('aaa102');
//			loadParameterMessage(aaa100,aaa102,loadParameterSucc2,loadParameterFail2);
//		}
//    }
    
    function loadvillage(grid,rowIndex,e){
		var row = rowIndex;
		e.cancel = true; 
		if(selectedRow2 != row){
			selectedRow2 = row;
			var rowData = grid.store.getAt(row);
			var aaa100 = "EAC131";
			var aaa102 = rowData.get('aaa102');
			list2aaa102 = null;
			list2aaa102 = aaa102;
			loadParameterMessage(aaa100,aaa102,loadParameterSucc2,loadParameterFail2);
		}
		
	
	}
//  function getEad137(grid,rowIndex,e){
//        var record=new Array();
//        record[0]=grid.store.data.itemAt(rowIndex).get('ead137');
//        record[1]=grid.store.data.itemAt(rowIndex).get('ead041_s');
//		window.returnValue=record;		
//		window.self.close();
//  }
    
     function loadParameterSucc2(response){
    	var benefitListStore=Ext.getCmp("list3").store;
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record(response.data[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		selectedRow2 = null;
  		canDo = true;
    }
    
    function loadParameterFail2(response){
    	odin.showErrorMessage(response);
    }
    
    
    
    
    function doEdit2(e){
    	var grid = e.grid;
    	var row = e.row;
		var column = e.column;
		var rowData = grid.store.getAt(row);
		
		var benefitListStore=Ext.getCmp("list2").store;
	
    	var flag = rowData.get('flag');
		if(flag == 0){
			benefitListStore.data.itemAt(row).set("flag",2);
		}   
		canSave = true; 
    }
    
    function doEdit3(e){
    	var grid = e.grid;
    	var row = e.row;
		var column = e.column;
		var rowData = grid.store.getAt(row);
		
		var benefitListStore=Ext.getCmp("list3").store;
	
    	var flag = rowData.get('flag');
		if(flag == 0){
			benefitListStore.data.itemAt(row).set("flag",2);
		}   
		canSave = true; 
    }
   
    function doDelete2(){
    	
    	if(!canDo){
    		alert("请先在“代码表”中选定一项！");
    		return;	
    	}
   
    	if(selectedRow2 == null){
			alert("请先选择要删除的行！");
			return;
		}
		
		var benefitListStore=Ext.getCmp("list2").store;
		var listData=new Array();
	
		deleteData[num] = benefitListStore.getAt(selectedRow2).data; 
		num++;
	
		var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
	  		if(i != selectedRow2){
	  			listData[j]=new Ext.data.Record({});
	  			listData[j].data.aaz093=benefitListStore.data.itemAt(i).get('aaz093');
		  		listData[j].data.aaa100=benefitListStore.data.itemAt(i).get('aaa100');
		  		listData[j].data.aaa102=benefitListStore.data.itemAt(i).get('aaa102');
		  		listData[j].data.aaa103=benefitListStore.data.itemAt(i).get('aaa103');
		  		listData[j].data.aaa105=benefitListStore.data.itemAt(i).get('aaa105');
		  		listData[j].data.aae100=benefitListStore.data.itemAt(i).get('aae100');
		  		listData[j].data.aaa104=benefitListStore.data.itemAt(i).get('aaa104');
		  		listData[j].data.flag=benefitListStore.data.itemAt(i).get('flag');
		  		j++;		
		  	}	
		}
		
		benefitListStore.removeAll();
	    benefitListStore.add(listData); 		
		
		canSave = true;
		selectedRow2 = null;
		
    }
 	
 	    function doDelete3(){
    	
    	if(!canDo){
    		alert("请先在“代码表”中选定一项！");
    		return;	
    	}
   
    	if(selectedRow3 == null){
			alert("请先选择要删除的行！");
			return;
		}
		
		var benefitListStore=Ext.getCmp("list3").store;
		var listData=new Array();
	
		deleteData[num] = benefitListStore.getAt(selectedRow3).data; 
		num++;
	
		var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
	  		if(i != selectedRow3){
	  			listData[j]=new Ext.data.Record({});
	  			listData[j].data.aaz093=benefitListStore.data.itemAt(i).get('aaz093');
		  		listData[j].data.aaa100=benefitListStore.data.itemAt(i).get('aaa100');
		  		listData[j].data.aaa102=benefitListStore.data.itemAt(i).get('aaa102');
		  		listData[j].data.aaa103=benefitListStore.data.itemAt(i).get('aaa103');
		  		listData[j].data.aaa105=benefitListStore.data.itemAt(i).get('aaa105');
		  		listData[j].data.aae100=benefitListStore.data.itemAt(i).get('aae100');
		  		listData[j].data.aaa104=benefitListStore.data.itemAt(i).get('aaa104');
		  		listData[j].data.flag=benefitListStore.data.itemAt(i).get('flag');
		  		j++;		
		  	}	
		}
		
		benefitListStore.removeAll();
	    benefitListStore.add(listData); 		
		
		canSave = true;
		selectedRow3 = null;
		
    }
 	
    function save(){
    	if(!canSave){
    		alert("没有进行过操作！不用保存！");
    		return;
    	}
    	
    	odin.getGridJsonData("list2");
    	odin.getGridJsonData("list3");
        var gridJsonStr = Ext.util.JSON.encode(deleteData);
        
        document.all.deleteList.value = gridJsonStr;
        odin.submit(CodeParameterForm_HZYL,saveSucc,saveFail);  
        
    }
    
    function saveSucc(){
    	alert("保存成功！");
  		odin.reset();
    }
    
    function saveFail(response){
    	odin.showErrorMessage(response);
    }
    
//    function loadvillage(e){
////    	var row = e.row;
////		var column = e.column;
////		if(column == 1){
////			e.cancel = true; 
////		}else{
////			if(selectedRow2 != row){
////				selectedRow2 = row;
////			}
////		} 
//		
//		alert("ssss");
//    }


