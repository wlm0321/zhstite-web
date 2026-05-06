	var nNum=0;
	var aaz001;
	var aaz159;
	var aac001;
	var aaz001;
	var eac046=0;
	var aae019bak=0;
	var selectedRow=null;
	var canSave = false;
	function doSelect(record){		
		aac001 = record.aac001;
		document.all.aae135.value = record.aae135;
		document.all.aac003.value = record.aac003;
//		canSave = true;
	}
	
	function save(){
		aaz001=document.all.aaz001.value;
		
		if(!aac001){
			odin.alert("请先查找人员信息！");
			return;
		}
		if(!aaz001){
			odin.alert("请先查找单位信息！");
			return;
		}
		if(!canSave){
			odin.alert("请先添加项目信息！");
			return;
		}
		
		document.all.aac001.value=aac001;
		document.all.aaz159.value=aaz159;
		document.all.aaz001.value=aaz001;
		odin.getGridJsonData("griddata");
		odin.submit(specialpaybackForm,saveSuccess,failfun);
	
	}
	
	function saveSuccess(response){
		
		var	aaz002 = response.data;
  		if(confirm("是否打印支付金额收回审批表？")){
  			odin.billPrint("JX02010148",""," aaz002 "+aaz002,true);
  			odin.billPrint("JX02010149",""," aaz002 "+aaz002,true);
  			odin.billPrint("JX02010150",""," aaz002 "+aaz002,true);
  			odin.billPrint("JX02010151",""," aaz002 "+aaz002,true);
  		}
  		
//  		if(confirm("是否打印支付金额收回审批表？")){
//  			odin.billPrint("JX02010136",""," sno "+aaz002,false);
//  			odin.billPrint("JX02010137",""," sno "+aaz002,false);
//  			odin.billPrint("JX02010138",""," sno "+aaz002,false);
//  			odin.billPrint("JX02010139",""," sno "+aaz002,false);
//  		}
  		odin.alert("保存成功",doOther);
	}
		
		
		
	function doOther(){
		odin.reset();
	}
	
	function clear(){
  		odin.reset();
	}
	
	function failfun(response){	 
		odin.showErrorMessage(response);
//		odin.reset();
		return false;
	}	
   
     function doCount(){
     	
     }
     
     function doChange1(e){
     	var grid = e.grid;
	    var value = e.value;
	    var row = e.row;
     	var field = e.field;
	    var column = e.column;
	    var rowData = grid.store.getAt(row);
		if(column == 1){
			e.cancel = true; 
		}else{
			if(selectedRow != row){
				selectedRow = row;
			}
		} 
	    var benefitListStore=Ext.getCmp("griddata").store;
		aae019bak=benefitListStore.data.itemAt(row).get('aae019');
     }
     
     function doChange2(e){
     	change(e);
     	var grid = e.grid;
	    var value = e.value;
	    var row = e.row;
     	var field = e.field;
	    var column = e.column;
	    var rowData = grid.store.getAt(row);
	    
	    var benefitListStore=Ext.getCmp("griddata").store;
    	eac046 = eac046 + benefitListStore.data.itemAt(row).get('aae019')-aae019bak;
		document.all.eac046.value=eac046;
     }
		
	function doReset(){
    	odin.reset();
    }
	
	function doCancel(){
		odin.confirm('是否删除选中行？',showResult2,'提示');
    }
    
    showResult2 = function(btn){
		if(selectedRow == null){
			alert("请先选择要删除的行！");
			return;
		}
		if(btn=="ok"){     
			var grid=Ext.getCmp('griddata').store;
			var listData=new Array();
    		var records = odin.ext.getCmp('griddata').getSelectionModel().getSelections();
    		eac046=eac046-grid.data.itemAt(selectedRow).get("aae019");
    		
    		var j=0;   
	 		for(var i=0;i<grid.data.length;i++){  
		  		if(i != selectedRow){
		  			listData[j]=new Ext.data.Record({});
		  			listData[j].data.eaa050=grid.data.itemAt(i).get("eaa050");
		  			listData[j].data.aae019=grid.data.itemAt(i).get("aae019");
		  			j++;
		  		}
	 		}
	 		grid.removeAll();
	    	grid.add(listData);
	    	nNum=nNum-1;
			selectedRow = null;
			document.all.eac046.value=eac046;
			if(nNum==0){
				canSave = false;
			}
		
		}	
	}
    
    function doAdd(){		   
		if(aac001==null){
			alert("请先查找人员信息！");
			return;
		}
		
		nNum=nNum+1;
		odin.addGridRowData('griddata',{eaa050:'',aae019:0});
		canSave = true;
 	}
 	
   	function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}
	
	function change(e){
	    var grid = e.grid;
	    var field = e.field;
	    var value = e.value;
	    var row = e.row;
	  	var sel_data;
		if (odin.cueSelectArrayData.length > 0) {
			eval("window." + field + "_select = odin.cueSelectArrayData; ");
		}
	    if(eval("window."+field+"_select")){
	        sel_data  = eval(field+"_select");
	        for(i=0;i<sel_data.length;i++){
	            if(sel_data[i][1] == value){
	                grid.store.getAt(row).set(field,sel_data[i][0]);
	            }
	        }
	    }
	    var rowData = grid.store.getAt(row);
	}
 	

