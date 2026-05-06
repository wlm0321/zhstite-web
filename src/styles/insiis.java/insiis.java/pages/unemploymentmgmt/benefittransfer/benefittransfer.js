var aac001;
	function doSelect(record){
	  	aac001 = record.aac001;
	   document.all.aac001.value= record.aac001;
	
	    if(aac001!=null){   
			calcTotalMonths(aac001,CheckSuccess,CheckFail);	
		}
    }
	function CheckSuccess(response){
		document.all.aae013.value=response.data.aae013;
		var payFeeLst=response.data.payFeeLst;
		var gridItemStore=Ext.getCmp("gridItem").store;
		var itemData = new Array(payFeeLst.length);		
    	for(var i=0;i<payFeeLst.length;i++){
			itemData[i] = new Ext.data.Record({});
			itemData[i].data.aaz001 = payFeeLst[i].aaz001;
			itemData[i].data.aab001 = payFeeLst[i].aab001;
			itemData[i].data.aab004 = payFeeLst[i].aab004;
			//对以前做过失业登记的人显示失业登记
			if(payFeeLst[i].flag=='1'){
				itemData[i].data.ejc013="02";
			}else{
				itemData[i].data.ejc013="";
			}
			//加杠
			itemData[i].data.aae041 = new String(parseInt(new String(payFeeLst[i].aae041).substr(0,4)))+"-"+(new String(payFeeLst[i].aae041)).substr(4,2);		
			itemData[i].data.aae042 = new String(parseInt(new String(payFeeLst[i].aae042).substr(0,4)))+"-"+(new String(payFeeLst[i].aae042)).substr(4,2);		
			itemData[i].data.ajc092 = payFeeLst[i].ajc092;
			itemData[i].data.ejc006 = payFeeLst[i].ejc006;
			itemData[i].data.aaa101 = payFeeLst[i].aaa101;
		}
		gridItemStore.removeAll();
		gridItemStore.add(itemData);	

	}
	function CheckFail(response){
	odin.showErrorMessage(response);
	}	
	

	/////////////添加////////////
 	function doAdd(){
    	odin.addGridRowData('gridItem',{ejc013:'',aaz001:0,aab001:0,aab004:"",aae041:000000,aae042:00,ajc092:0,ejc006:0});  
    	CanSave=false;
 	}
	/////////////////////减少一行银行账号////////////////////////////////////////
    function doCancel(){
			odin.confirm('是否删除选中行？',showResult2,'提示');
    }  

	
	function doCount(e){
		var field = e.field;//变更列列名
        var originalValue = e.originalValue;//变更前的值
        var value = e.value;//变更后的值
        var grid = e.grid;
        var row = e.row;
        var column = e.column;
		var rowData = grid.store.getAt(row);
         odin.afterEditForEditGrid(e);
          var ajc092;
          var ejc006;
          
        if(field=='ajc092')
        {   	
//        	 ajc092=document.all.ajc092.value;
//        	 ajc092=parseInt(ajc092)+parseInt(value)-parseInt(originalValue);
        	 
        	 	var 	cc=0;
        	 	var grid22=Ext.getCmp('gridItem').store;
					for(var i=0;i<grid22.data.length;i++){
						if(grid22.data.itemAt(i).get('ejc013')!='01' || grid22.data.itemAt(i).get('ejc013')==null)  { 
								//城镇						
									cc=parseInt(grid22.data.itemAt(i).get('ajc092'))+parseInt(cc);																						
							}   	
     	  			}     	
     	  			document.all.ajc092.value=cc;	
        
        }
        
        if(field=='ejc006')
        {
//        	ejc006=document.all.ejc006.value;
//        	ejc006=parseInt(ejc006)+parseInt(value)-parseInt(originalValue);
        	
        	var 	dd=0;
        	var grid22=Ext.getCmp('gridItem').store;
					for(var i=0;i<grid22.data.length;i++){
					if(grid22.data.itemAt(i).get('ejc013')!='01' || grid22.data.itemAt(i).get('ejc013')==null)  { 							
								//农村
									dd=parseInt(grid22.data.itemAt(i).get('ejc006'))+parseInt(dd);																		
							}   	
     	  			}     	
     	  			document.all.ejc006.value=dd;		
        }
        
         if(field=='ejc013') {  		     		
        			var grid22=Ext.getCmp('gridItem').store;
        			var 	aa=0,bb=0;
					for(var i=0;i<grid22.data.length;i++){
					if(grid22.data.itemAt(i).get('ejc013')!='01')  { 
								//城镇						
									aa=parseInt(grid22.data.itemAt(i).get('ajc092'))+parseInt(aa);							
								//农村
									bb=parseInt(grid22.data.itemAt(i).get('ejc006'))+parseInt(bb);																		
							}   	
     	  			}     	
     	  			document.all.ajc092.value=aa;	
     	  			document.all.ejc006.value=bb;		
        }
        
 
        odin.afterEditForEditGrid(e);
	}
	
	
	function query(){}
	function clear(){}
	function compute(){
	
}
	
	
	
	function save(){
			
      	if(aac001==null || aac001==''){
			odin.alert("请先点击查找！");
			return;
		}
		var addStore = Ext.getCmp('gridItem').store;
		var saveData = new Array(); 	
		var aa=0;	
		var j=0;    
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			if(check == true){
				aa = aa+1;
				j++;	
				saveData[j]={};
				saveData[j].aaz001=addStore.data.itemAt(i).get('aaz001');
		  		saveData[j].aae041=addStore.data.itemAt(i).get('aae041');
		  		saveData[j].aae042=addStore.data.itemAt(i).get('aae042');
		  		saveData[j].ajc092=addStore.data.itemAt(i).get('ajc092');
				saveData[j].ejc006=addStore.data.itemAt(i).get('ejc006');		
			
			};		
		}
		if(aa==0){
			odin.alert("请选中勾选框");
					canSave= false;
    				return;
		}			
		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.saveData.value = gridJsonStr;
	  	odin.submit(document.BenefitTransferForm,saveSucc,saveFail);
	  
	}
	
	
	var aaz002 ;	 
	function saveSucc(response){
		odin.alert('保存成功',dother);
		aaz002 = response.data;	
		println(aaz002);
		
	}
	
	function dother(){
		odin.reset();
	}
	
	
	function println(aaz002){	
		if(confirm("是否打印职工参保信息表？")){
			var addStore = Ext.getCmp('gridItem').store;
			for(var i=0; i<addStore.data.length;i++){
					var check = addStore.data.itemAt(i).get('check');
					if(check == true){
						var aae041 = new String(parseInt(new String(addStore.data.itemAt(i).get('aae041')).substr(0,4)))+new String(addStore.data.itemAt(i).get('aae041')).substr(5,2);
						odin.billPrint("JX02010046","", " aaz002 "+aaz002+" aae041 "+aae041 ,true);								
					}					
			}					
		}
		odin.alert('保存成功',dother);	
	}
	
	function saveFail(response){
		odin.showErrorMessage(response);
	}
	
	
	function checkBoxClick(rowIndex,colIndex,dataIndex,grid){
 		var check=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("check");
 		if(Ext.getCmp(grid).store.data.itemAt(rowIndex).get("aaa101")=="已转移"){		
 			Ext.getCmp(grid).store.data.itemAt(rowIndex).set("check",false);
 		}
	 }
	
	

