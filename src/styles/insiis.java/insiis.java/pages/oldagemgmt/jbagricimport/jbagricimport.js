var canSave = false;
function doSelect(response){
	document.all.aac001.value = response.aac001;
	document.all.aac006.value = response.aac006;
	document.all.aac004.value = response.aac004;
	document.all.aae135.value = response.aae135;
	document.all.aac003.value = response.aac003;
	var aac001 = response.aac001;
	Ac02Info(aac001,Ac02InfoSuc,null);
	Ac20Info(aac001,Ac20InfoSuc,null);
}
function Ac02InfoSuc(response){
	document.all.aaz159.value = response.data.aaz159;
	
}
function Ac20InfoSuc(response){
	
	document.all.aaz001.value = response.data.aaz001;
}

function checkAae046(){
		var eae046=document.all.eae046.value;
		if(eae046!=""&&eae046!=null){
			 if(eae046.length<8){
	          alert("开始年月格式不对，手动输时正确的格式为『20110909』！");
	          document.all.eae046.value="";
			  document.all.eae046.focus();
	          return false;
			 }
		}
}
function add(){

       var aac001=document.all.aac001.value;
	   var aae022=document.all.aae022.value; 
	   var aae024=document.all.aae024.value;
	   var eae045=document.all.eae045.value;
	   var aae058=parseFloat(document.all.aae024.value)+parseFloat(document.all.aae022.value);
	   var date0 = document.all.eae046.value;
	   var enc110 = document.all.enc110.value;  
		eae046=date0.replace(/(-)/g,"");
       

		if(document.all.aac001.value!==null && document.all.aac001.value!=='')
		{	
			if(document.all.aae022.value == null || document.all.aae022.value == ""){
				alert("个人缴费金额不能为空");
			return false;
				}			
			if(document.all.eae046.value == null || document.all.eae046.value == ""){
				alert("缴费时间不能为空");
				return false;
			}
			if(document.all.enc110.value == null || document.all.enc110.value == ""){
				alert("老农保编号不能为空");
				return false;
			}
			   odin.addGridRowData('grid1',{aac001:aac001,aae022:aae022,aae024:aae024,eae045:eae045,aae058:aae058,enc110:enc110,eae046:eae046});	
				}else{		
			alert("请增加数据");
			return false;
				 }
//	    document.all.aae022.value = ''; 
//	    document.all.aae024.value = '';
//	    document.all.eae045.value = '';
//	    document.all.aae058.value = '';	    
//	    document.all.eae046.value = '';
//	    document.all.enc110.value = '';  
	    canSave=true;
		
}
 
 function del(){
 	var store = Ext.getCmp('grid1').store;
	var grid1Data=new Array();
	var i=0;
	while(i<store.data.length-1){ 
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.aac001=store.data.itemAt(i).get('aac001');
		grid1Data[i].data.aae022=store.data.itemAt(i).get('aae022');
		grid1Data[i].data.aae024=store.data.itemAt(i).get('aae024');
		grid1Data[i].data.eae045=store.data.itemAt(i).get('eae045');
		grid1Data[i].data.aae058=store.data.itemAt(i).get('aae058');		
		grid1Data[i].data.eae046=store.data.itemAt(i).get('eae046');
		grid1Data[i].data.enc110=store.data.itemAt(i).get('enc110');
		i++;
	}

	    store.removeAll();
		store.add(grid1Data);
 }

function aftereditor(e){
	
	 var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
             	rowData.set('aac001',rowData.get('aac001'));
             	rowData.set('aae022',rowData.get('aae022'));
             	rowData.set('aae024',rowData.get('aae024'));
             	rowData.set('eae045',rowData.get('eae045'));
             	rowData.set('aae058',rowData.get('aae058'));
             	rowData.set('eae046',rowData.get('eae046'));
             	rowData.set('enc110',rowData.get('enc110'));
}

function getRow(e){
		    var grid = e.grid; 
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var length = grid.store.data.length;
        document.all.rowId.value=row;
}
       function doReset(){
    	odin.reset();
    }
function save(){
		var aac001 = document.all.aac001.value;
		var aaz001 = document.all.aaz001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
//		if(!canSave){
//			alert("请输入缴费金额");
//			return;
//		}
		
//		odin.ext.getCmp('grid1').stopEditing(); 
//      	odin.getGridJsonData("grid1"); 
//   alert(odin.getGridJsonData("grid1"));   	
     	var acn1Store=Ext.getCmp("grid1").store;
  		var acn1Data=new Array();
  		if(acn1Store.data.length==0){
  			alert("为空，请不要点击保存");
  			return false;
  		}
  		
  		var j=0; 
  			for(var i=0;i<acn1Store.data.length;i++){  
			    		acn1Data[j]={};
			    		acn1Data[j].aac001 = acn1Store.data.itemAt(i).get("aac001");
			    		acn1Data[j].aae022 = acn1Store.data.itemAt(i).get("aae022");
			    		acn1Data[j].aae024 = acn1Store.data.itemAt(i).get("aae024");
			    		acn1Data[j].eae045 = acn1Store.data.itemAt(i).get("eae045");
			    		acn1Data[j].aae058 = acn1Store.data.itemAt(i).get("aae058");
			    		acn1Data[j].eae046 = acn1Store.data.itemAt(i).get("eae046");
			    		acn1Data[j].enc110 = acn1Store.data.itemAt(i).get("enc110");
			    		j++;			    		
		 		}	
			var ab02Store = Ext.util.JSON.encode(acn1Data);//把数组打包成json
		 	document.all.saveData.value = ab02Store;		
     	odin.submit(JBAgricImportForm,saveSuc,null);
		}	
		
		function saveSuc(){
			alert("保存成功");
			odin.reset();
		}

