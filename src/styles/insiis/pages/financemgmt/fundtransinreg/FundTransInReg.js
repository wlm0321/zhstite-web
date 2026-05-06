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
			 
			  //if(Ext.getCmp('ad55List').store.getAt(i).get('ead041')==""){
			  //	odin.alert("金额不能为0");
		       //	return false; 
			  //}
			  //else{
			    var ead041=Ext.getCmp('ad55List').store.getAt(i).get('ead041');
			  //}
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
		odin.setSelectValue('ead014',response.data[1].key);
	}else{
		odin.setSelectValue('ead014',response.data[0].key);
	}
}
	
function getDataDictionarySuccess(response){
	odin.reSetSelectData('ead134',response.data);
	odin.setSelectValue('ead134',response.data[0].key);
	var ead134 = document.all.ead134.value;
	if(ead134 == 1001 || ead134 == 1002 || ead134 == 1003){
		document.all.aaa121.value = 'D10004';
	}
	else if(ead134 == 1101 || ead134 == 1102 || ead134 == 1103){
		document.all.aaa121.value = 'D10033';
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
//	if(document.all.ead041.value==0){
//       odin.alert("转移基金金额不能为零");
//       return false;   
//    }	
	var a = 0.0;
	for(i=0;i<Ext.getCmp('ad55List').store.getCount();i++){
		 if(Ext.getCmp('ad55List').store.getAt(i).get('check')){
		   a = parseInt(a) + parseInt(Ext.getCmp('ad55List').store.getAt(i).get('ead041'));
		 }
	  }
	  a=Math.round(a*100)/100;
	if(document.all.ead041.value<a){
		odin.alert("明细金额总和不能大于转入基金金额");
       return false;
	}	
	odin.getGridJsonData("ad55List");
	odin.submit(document.fundTransInRegForm,doSuccess,null);
   }
	
	function doSuccess(rm){
  		odin.alert("保存成功");
  		odin.reset();
  	}
  	
	function add(){
   		odin.addGridRowData('ad55List',{check:true,ead137:'0',aaz308:'0',aac003:'',aaa157:'',ead041:'0',aae135:'',ead164:'0'});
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
			ead134 = ead134.substring(0,2)+'0009';
			var str = "aaa102 in('"+ead134+"')"
			odin.loadDataForSelectStore('aaa157_filter','AAA157',null,str);
		}
	}	
	function clear(){
  		odin.reset();
  	}
	
function query(){
	  var aae140=null;
	  var aaa121 = document.all.aaa121.value;
	  if(MDParam.param2=='10,11'){
	  	if(aaa121=='D10004'){
	  		 aae140='10';	
	  	}else{
	  		 aae140='11';	
	  	}
	  }else {
	     aae140='50';
	  }
	  var aaz001;
	  if(document.all.aaz001.value==""){
	    aaz001=0.0;
	  }else{
	    aaz001=document.all.aaz001.value;
	  }
	  var ead014 = document.all.ead014.value;
	  var aae002;
	  if(document.all.aae002.value==""){
	     aae002=0.0;
	  }else{
	    aae002=document.all.aae002.value;
	  }
	  var ead131 = document.all.ead131_s.value;
	  var ead138 = document.all.ead138_s.value;
	  var aae135 = document.all.aae135.value;
	  var aac003 = document.all.aac003.value;
	  getPersonName(aae140,aaz001,ead014,aae002,ead131,ead138,aae135,aac003,getPersonNameSuccess,null);
}	
 function getPersonNameSuccess(response){
    var ad55ListStore=Ext.getCmp("ad55List").store;
  	var ad55ListData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ad55ListData[i]=new Ext.data.Record({});
  			ad55ListData[i].data.check=false;
  			ad55ListData[i].data.aac003=response.data[i].aac003;
  			ad55ListData[i].data.aaz308=response.data[i].aaz308;
  			ad55ListData[i].data.aae135=response.data[i].aae135;
  			ad55ListData[i].data.ead138=response.data[i].ead138;
  			ad55ListData[i].data.aaa157="100009";
  			ad55ListData[i].data.ead041="0";
  			ad55ListData[i].data.ead137=0;
  		}       			
  		ad55ListStore.removeAll();
  		ad55ListStore.add(ad55ListData);  		
}
  

