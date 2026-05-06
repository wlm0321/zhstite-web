function checkrepeat(e){
        var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var eab001_grid = rowData.get('ead041');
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
        if(field=="ead041"){
          var parm=MDParam.param1;
          for(i=0;i<Ext.getCmp('ad55List').store.getCount();i++){
		     if(Ext.getCmp('ad55List').store.getAt(i).get('aac003')==""){
			  	odin.alert("姓名不能为空");
		       	return false; 
			  }else{
			     var aac003=Ext.getCmp('ad55List').store.getAt(i).get('aac003');
			  }
			  
			  if(Ext.getCmp('ad55List').store.getAt(i).get('ead041')==""){
			  	odin.alert("金额不能为空");
		       	return false; 
			  }else{
			     var ead041=Ext.getCmp('ad55List').store.getAt(i).get('ead041');
			  }
			  //根据输入的明细金额查询该明细金额时候已有重复金额
			  repeatcheck(parm,aac003,ead041,repeatcheckSuccess,null);
          }
       }
}
function repeatcheckSuccess(response){
    var result= response.data;
    if(!result){
        odin.confirm('你输入的金额已经出现重复记录是否继续？',function(btn){     
		 if(btn=='ok'){
			return true;
		}else{
			odin.reset();
		}    
	        },'提示');
    }
}
function getCommunityBulwarkAccountSuccess(response){
	odin.reSetSelectData('ead014',response.data);
	if(MDParam.param2=='10,11'){
		odin.setSelectValue('ead014',response.data[0].key);
		//alert(response.data[1].key+"response.data[1].key");
	}else{
		odin.setSelectValue('ead014',response.data[0].key);
		//alert(response.data[0].key+"response.data[0].key");
	}
}
	
function getDataDictionarySuccess(response){
	odin.reSetSelectData('ead134',response.data);

	odin.setSelectValue('ead134',response.data[0].key);
	var ead134 = document.all.ead134.value;
	if(ead134 == 1001 || ead134 == 1002 || ead134 == 1003){
		//企业
		document.all.aaa121.value = 'D10004';
	}
	else if(ead134 == 1101 || ead134 == 1102 || ead134 == 1103){
		//机关
		document.all.aaa121.value = 'D10033';
	}else if(ead134== 1004){
		document.all.aaa121.value = 'D10010';//居保
		}else{
			
		document.all.aaa121.value = MDParam.param1;
	}
}



function changed(){
	var ead134 = document.all.ead134.value;
	if(ead134 == 1001 || ead134 == 1002 || ead134 == 1003){
		document.all.aaa121.value = 'D10004';
	}
	else if(ead134 == 1101 || ead134 == 1102 || ead134 == 1103){
		document.all.aaa121.value = 'D10033';
	}else if(ead134== 1004){
		document.all.aaa121.value = 'D10010';
		}else{
		document.all.aaa121.value = MDParam.param1;
	}
}

function doSave(){	
    if(Ext.getCmp('ad55List').store.getCount()<=1){
       saveok();
    }
	for(i=0;i<Ext.getCmp('ad55List').store.getCount();i++){
	  if(Ext.getCmp('ad55List').store.getAt(i).get('aac003')==""){
	  	odin.alert("姓名不能为空");
       	return false; 
	  }else{
	     var name=Ext.getCmp('ad55List').store.getAt(i).get('aac003');
	  }
	  
	  if(Ext.getCmp('ad55List').store.getAt(i).get('aaa157')==""){
	  	odin.alert("请选择基金款项");
       	return false; 
	  }
	  
	  if(Ext.getCmp('ad55List').store.getAt(i).get('ead041')==""){
	  	odin.alert("金额不能为空");
       	return false; 
	  }else{
	     var money=Ext.getCmp('ad55List').store.getAt(i).get('ead041');
	  }
	  
	  for(j=i+1;j<Ext.getCmp('ad55List').store.getCount();j++){
	     if(Ext.getCmp('ad55List').store.getAt(j).get('aac003')==name&&Ext.getCmp('ad55List').store.getAt(j).get('ead041')==money){
	     odin.confirm('你输入的金额出现了重复的多条记录是否继续？',function(btn){     
		 if(btn=='ok'){
			saveok();
		}else{
		    odin.reset();
			return false;
		}    
	        },'提示');
	     }else{
	     saveok();
	     return false;
	     }
	  }
	}
} 
   function saveok(){
   	if(document.all.ead041.value==0){
       odin.alert("转移基金金额不能为零");
       return false;   
    }	
	var a = 0.0;
	for(i=0;i<Ext.getCmp('ad55List').store.getCount();i++){
	  a = a + Ext.getCmp('ad55List').store.getAt(i).get('ead041');
	  }
	  a=Math.round(a*100)/100;
	/*if(document.all.ead041.value<a){
		odin.alert("明细金额总和不能大于转入基金金额");
       return false;
	}*/	
	odin.getGridJsonData("ad55List");
	odin.submit(document.jgmedFundTransInRegForm,doSuccess,null);
   }
	
	function doSuccess(rm){
  		odin.alert("保存成功!");
  		odin.reset();
  	}
	function add(){
   		odin.addGridRowData('ad55List',{ead137:'0',aaz308:'',aac003:'',aaa157:'',ead041:'',aae135:'',ead164:'0'});
	}
	
	function deleteRow(){
		var grid = Ext.getCmp('ad55List');
		var store = grid.store;
		for (i = 0; i < store.getCount(); i++) {
			if(store.getAt(i).get('check')){
				store.remove(store.getAt(i));
			}
		}
	}
	
	function filter(e){
		var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
		var ead134 = document.all.ead134.value;
		if(ead134!= '' || ead134!=null){
			if(ead134=='2003'){
				//医保转入
				ead134 ='200026';
			}
			if(ead134=='1101'||ead134=='1102'||ead134=='1103'){
				ead134='110006';//事业转入
			}
			if(ead134=='5001'||ead134=='5002'||ead134=='5003'){
				ead134='500003';//失业转入
			}
			if(ead134=='1001'||ead134=='1002'||ead134=='1003'||ead124=='1004'){
				ead134='100006';//企业转入
			}
			var str = "aaa102 in('"+ead134+"')"
			odin.loadDataForSelectStore('aaa157_filter','AAA157',null,str);
			
		}
//	if(MDParam.param2=='20'){//医保
//		odin.loadDataForSelectStore('aaa157_filter','AAA157',null,'200026');
//	}
	}

	function clear(){
	  odin.reset();
	}
	
		
	

