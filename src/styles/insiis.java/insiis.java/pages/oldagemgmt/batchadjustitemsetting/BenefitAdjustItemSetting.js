
	var canSave = false;
	var selectedRow = null;
	var deleteData = new Array();
	var num = 0;
	
	function aaa000Change(){
		var aaa000 = document.all.aaa000.value;
		if(aaa000==null || aaa000==""){
			odin.setSelectValue("eae003","");
			return;
		}
		if(aaa000=="1"){
			var benefitListStore=Ext.getCmp("list").store;
			benefitListStore.removeAll();
		}
		if(aaa000=="0"){
			odin.setSelectValue("eae003","");
			loadAllBatchAdjustItems(null,loadSucc,loadFail);
		}
		canSave = false;	
	}
	
	
	function eae003Change(){	
		
		canSave = false;
		var aaa000 = document.all.aaa000.value;
		if(aaa000==null || aaa000==""){
			odin.setSelectValue("eae003","");
			odin.alert("请先选择“调整模块”！");
			return;
		}	
		var eae003 = document.all.eae003.value;
		if(eae003==null || eae003==""){
			return;
		}	
		if(aaa000=="1"){
			var benefitListStore=Ext.getCmp("list").store;
			benefitListStore.removeAll();
			loadAllBatchAdjustItems(eae003,loadSucc,loadFail);
		}
	}
	
	function loadSucc(response){
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record(response.data[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
	}
	
	function loadFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}	
	
	function openBenefitQuery(){
		var eae003 = document.all.eae003.value;
		if(eae003==null || eae003==""){
			odin.alert("请先选择“待遇类别”！");
			return;
		}
		
		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/BenefitQuery.jsp?eae003="+eae003,null,"help:no;status:no;dialogWidth:32;dialogHeight:22");
	
		if(rs){
			
			var eae015 = "ac61.a"+rs.aaa036;
			var eae016 = rs.aaa037;	
			var benefitListStore=Ext.getCmp("list").store;
			
			var aaa000 = document.all.aaa000.value; 
			if(aaa000=="1"){
				for(var i=0;i<benefitListStore.data.length;i++){  
	  				if(benefitListStore.data.itemAt(i).get('eae015') == eae015+"tz"){
	  					odin.alert("列表中已经存在该项目！");
	  					return;		
	  				}		
		  		}
		  		eae015 = "ac61.a"+rs.aaa036+"tz";
			}	
			if(aaa000=="0"){
				for(var i=0;i<benefitListStore.data.length;i++){  
	  				if(benefitListStore.data.itemAt(i).get('eae015') == eae015 || benefitListStore.data.itemAt(i).get('eae015') == eae015+"rt"){
	  					odin.alert("列表中已经存在该项目！");
	  					return;		
	  				}		
		  		}
		  		eae015 = "ac61.a"+rs.aaa036+"rt";
			}	
		  	
			odin.addGridRowData('list',{eae015:eae015,eae016:eae016,flag:'1'});
    		canSave = true;
		}	
	}
	
	function doReady(e){
    	var grid = e.grid;
		selectedRow = e.row;
		e.cancel = true;
	}
	
	function doDelete(){
		if(selectedRow == null){
			odin.alert("请先选择要删除的行！");
			return;
		}
		
		var benefitListStore=Ext.getCmp("list").store;
		var listData=new Array();
	
		var eae015 = benefitListStore.data.itemAt(selectedRow).get('eae015');
		if(eae015.indexOf("rt") == -1){
			odin.alert("选中的该项目为固定查询的项目,不能删除！");
			return;
		}
		
		deleteData[num] = benefitListStore.getAt(selectedRow).data; 
		num++;
		
		var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
	  		if(i != selectedRow){
	  			listData[j]=new Ext.data.Record({});
	  			listData[j].data.eae015=benefitListStore.data.itemAt(i).get('eae015');
		  		listData[j].data.eae016=benefitListStore.data.itemAt(i).get('eae016');
		  		listData[j].data.flag=benefitListStore.data.itemAt(i).get('flag');	
		  		j++;		
		  	}	
		}
		
		benefitListStore.removeAll();
	    benefitListStore.add(listData); 		
		
		canSave = true;
		selectedRow = null;
	}
	
	function save(){
    	if(!canSave){
    		odin.alert("没有进行过操作！不用保存！");
    		return;
    	}
    	
    	odin.getGridJsonData("list");
        var gridJsonStr = Ext.util.JSON.encode(deleteData); 
        document.all.deleteList.value = gridJsonStr;
        
        odin.submit(batchAdjustItemForm,saveSucc,saveFail);  
        
    }
	
	function saveSucc(response){
		odin.alert("保存成功");
  		odin.reset(); 
	}
	
	function saveFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	

