	var aac001;
	var row;
	function findPersonInfo(response){
	  aac001=response.aac001;
	  document.all.aac001.value = aac001;
	  document.all.aac006.value = response.aac006;
      if(aac001!=""){
         getins222Info(aac001,getins222InfoSucc,null);      
 	  }
	}
	
	function clear(){
	  odin.reset();
	}
	function save(){
		odin.getGridJsonData("grid");

        odin.submit(document.suburbiainsure222Form,saveSuccess,null);  
		   
	}
	
	function saveSuccess(){
		alert("保存成功！");
		odin.reset();
	}
	
	function getins222InfoSucc(response){
    	var gridStore=odin.ext.getCmp("grid").store;
        var grid1Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check = false;
  			grid1Data[i].data.enc001=response.data[i].enc001;
  			grid1Data[i].data.aae007=response.data[i].aae007;
  			grid1Data[i].data.aae008=response.data[i].aae008;
  			grid1Data[i].data.aae009=response.data[i].aae009;
  			year=response.data[i].aae009/12;
			month=response.data[i].aae009%12;
	 		if (year >= 0){
        		year = Math.floor(year); //返回值为小于等于其数值参数的最大整数值。
    		}else{
        		year = Math.ceil(year); //返回值为大于等于其数字参数的最小整数。
    		}
			grid1Data[i].data.year=year+'年'+month+'月';
  		}  		
  		gridStore.removeAll();
  		gridStore.add(grid1Data);
     }
     
	var aae009 = 0;
     function afterChange(e){
     	var grid = e.grid;
        var field = e.field;
        var value = e.value;
        row = e.row;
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
        
//     	var grid = e.grid;
//     	var value = e.value;
//     	row = e.row;
     	var column = e.column;
     	var rowData = grid.store.getAt(row);
		var aac006 = document.all.aac006.value;
		aae007 = rowData.get("aae007");
		aae008 = rowData.get("aae008");
		if(aae007 != null && aae007 != '' && aae007 != 0 && aae007 >190000 && aae008 != null && aae008 != '' && aae008 != 0 && aae008 >190000){
			
			var year_a=aae007.toString().substring(0,4);
		 	var month_a=aae007.toString().substring(4,6);
		 	var year_b=aac006.substring(0,4);
		 	var month_b=aac006.substring(4,6);
		 	var year_c=aae008.toString().substring(0,4);
		 	var month_c=aae008.toString().substring(4,6)
		 	if(aae008>=201001){
		 		alert("结束年月大于2010年1月");
		 		return false;
		 	}
		 	if((year_a-year_b)*12+1*month_a-1*month_b<192){
		 		alert("开始年限小于16周岁");
		 		return false;
		 	};
		 	if((year_c-year_b)*12+1*month_c-1*month_b>=720){
		 		alert("开始年限大于60周岁");
		 		return false;
		 	};
		 	//alert(month_begin);
			calc(aae007,aae008,calcSucc);
		}

     }

	function calcSucc(response){
		odin.ext.getCmp('grid').store.data.itemAt(row).set('aae009',response.data);
		year=response.data/12;
		month=response.data%12;
	 	if (year >= 0){
        	year = Math.floor(year); //返回值为小于等于其数值参数的最大整数值。
    	}else{
        	year = Math.ceil(year); //返回值为大于等于其数字参数的最小整数。
    	}
		odin.ext.getCmp('grid').store.data.itemAt(row).set('year',year+'年'+month+'月');
	}

	
    function doAdd(){
		odin.addGridRowData('grid',{check:true,aae007:'',aae008:'',aae009:'',enc001:''});
	}
	
	function doRemoveAll(){
		odin.confirm('是否删除选中行？',showResult2,'提示');
	}  
	showResult2 = function(btn){
		if(btn=="ok"){     
    	var grid=Ext.getCmp('grid').store;
    	var records = odin.ext.getCmp('grid').getSelectionModel().getSelections();
	    var count = records.length;
	    for(var i=0;i<count;i++)
		    grid.remove(records[i]);
		}       
	}
	
	
	
 

