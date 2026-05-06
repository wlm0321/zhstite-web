	function doSelect(record,regdata){
		//人员ID
		document.all.aac001.value = record.aac001;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		//工伤发生时间
		document.all.alc020s.value = odin.Ajax.formatDate(regdata.alc020);
		//伤害部位
		document.all.alc022.vaule = regdata.alc022;
		var alc020 = odin.Ajax.formatDate(regdata.alc020);
    	var alc020s = alc020.replace("-","");
		document.all.alc020.value = alc020s.replace("-","");
		//工伤时所在单位
		document.all.aaz001.value = regdata.aaz001;
		//工伤认定ID
		document.all.aaz127.value = regdata.aaz127;
		
	}
	function getInfo1(record,index){
		document.all.eaz134.value=record.get('key');
		document.all.akb020.value=record.get('value');  
		var eaz134 = document.all.eaz134.value;
		query1(eaz134,querysuccess,queryfail);
	}
	function querysuccess(response){
		document.all.aae006.value=response.data.aae006;
		document.all.aae004.value=response.data.aae004;
		//document.all.aae008.value=response.data.aae008;
		odin.setSelectValue("aae008",response.data.aae008);
		document.all.aae009.value=response.data.aae009;
		document.all.aae010.value=response.data.aae010;
		document.all.aae031.value=SysParam.sysdate.format('Y-m-d');
	}
	function queryfail(){
		alert("fail");
	}
function aae010Change(){
var aae010 = document.all.aae010.value;
var eaz049 = document.all.eaz049.value;
var aae009 = document.all.aae009.value;
if(aae010==null || aae010=="" || eaz049==null || eaz049=="" || aae009==null || aae009==""){
     return;
     }
}
	function click(){
	   var aac001=document.all.aac001.value;
	   var qemDTO = {};
	   qemDTO.aac001=aac001;
	   	var aae031=document.all.aae031.value;
  		var date1 = aae031;
		var yy = date1.toString().substr(0,4);
		var mm= date1.toString().substr(5,2);
		var dd= date1.toString().substr(8,2);
		var sysdate=yy+mm+dd;
	  odin.addGridRowData('grid1',{aka020:'',ake001:'',aka063:'',aka074:'',aka070:'',aka052:'',aka068:'',akc226:'',aka069:'',akc228:'',akc268:'',aka070:'',eke022:'',akc401:'',akc402:'',eke023:'',eke024:'',ake007:sysdate,akc268:'',eke022:'',费用分组:0});
	}
		function click1(){
		var store = Ext.getCmp('grid1').store;
		var grid1Data=new Array();
 		grid1Data_old=new Array();
		var i=0;
		var k=0;	
 		while(i<store.data.length){ 
	    if(store.data.itemAt(i).get('check')==false||store.data.itemAt(i).get('check')==null){
	  		grid1Data[i]=new Ext.data.Record({});
		  	grid1Data[i].data.check=false;
		  	grid1Data[i].data.aka020=store.data.itemAt(i).get('aka020');
  			grid1Data[i].data.aka074=store.data.itemAt(i).get('aka074');
  			grid1Data[i].data.aka052=store.data.itemAt(i).get('aka052');
  			grid1Data[i].data.aka068=store.data.itemAt(i).get('aka068');
  			grid1Data[i].data.akc226=store.data.itemAt(i).get('akc226');
  			grid1Data[i].data.aae019=store.data.itemAt(i).get('aae019');
  	        grid1Data[i].data.djxe=store.data.itemAt(i).get('djxe');
  			grid1Data[i].data.aka069=store.data.itemAt(i).get('aka069');
  			grid1Data[i].data.akc228=store.data.itemAt(i).get('akc228');
  			grid1Data[i].data.eke010=store.data.itemAt(i).get('eke010');
  			grid1Data[i].data.aka070=store.data.itemAt(i).get('aka070');
  			grid1Data[i].data.eke022=store.data.itemAt(i).get('eke022');
  			grid1Data[i].data.akc268=store.data.itemAt(i).get('akc268');
  	    	grid1Data[i].data.aaz231=store.data.itemAt(i).get('aaz231');
  			grid1Data[i].data.aka063=store.data.itemAt(i).get('aka063');
  			grid1Data[i].data.aka065=store.data.itemAt(i).get('aka065');
  			grid1Data[i].data.ake003=store.data.itemAt(i).get('ake003');
  			grid1Data[i].data.ake007=store.data.itemAt(i).get('ake007');
  			grid1Data[i].data.ake001=store.data.itemAt(i).get('ake001');
  			grid1Data[i].data.aae013=store.data.itemAt(i).get('aae013');
  			grid1Data[i].data.akc401=store.data.itemAt(i).get('akc401');
  			grid1Data[i].data.akc402=store.data.itemAt(i).get('akc402');
			grid1Data[i].data.费用分组=store.data.itemAt(i).get('费用分组');	   
		  			i++;		
  	}
  	 else if(store.data.itemAt(i).get('check')!=null){
  			grid1Data_old[k]=new Ext.data.Record({});
		  	grid1Data_old[k].data.check=true;
		  	grid1Data_old[k].data.aka020=store.data.itemAt(i).get('aka020');
  			grid1Data_old[k].data.aka074=store.data.itemAt(i).get('aka074');
  			grid1Data_old[k].data.aka052=store.data.itemAt(i).get('aka052');
  			grid1Data_old[k].data.aka068=store.data.itemAt(i).get('aka068');
  			grid1Data_old[k].data.akc226=store.data.itemAt(i).get('akc226');
  			grid1Data_old[k].data.aae019=store.data.itemAt(i).get('aae019');
  	        grid1Data_old[k].data.djxe=store.data.itemAt(i).get('djxe');
  			grid1Data_old[k].data.aka069=store.data.itemAt(i).get('aka069');
  			grid1Data_old[k].data.akc228=store.data.itemAt(i).get('akc228');
  			grid1Data_old[k].data.eke010=store.data.itemAt(i).get('eke010');
  			grid1Data_old[k].data.aka070=store.data.itemAt(i).get('aka070');
  			grid1Data_old[k].data.eke022=store.data.itemAt(i).get('eke022');
  			grid1Data_old[k].data.akc268=store.data.itemAt(i).get('akc268');
  	    	grid1Data_old[k].data.aaz231=store.data.itemAt(i).get('aaz231');
  			grid1Data_old[k].data.aka063=store.data.itemAt(i).get('aka063');
  			grid1Data_old[k].data.aka065=store.data.itemAt(i).get('aka065');
  			grid1Data_old[k].data.ake003=store.data.itemAt(i).get('ake003');
  			grid1Data_old[k].data.ake007=store.data.itemAt(i).get('ake007');
  	//嘉兴新加
  		    grid1Data_old[k].data.ake001=store.data.itemAt(i).get('ake001');
  		    grid1Data_old[k].data.aae013=store.data.itemAt(i).get('aae013');
  		    grid1Data_old[k].data.akc401=store.data.itemAt(i).get('akc401');
  			grid1Data_old[k].data.akc402=store.data.itemAt(i).get('akc402');
			  		grid1Data_old[k].data.费用分组=store.data.itemAt(i).get('费用分组');	   
 			        store.remove(store.data.itemAt(i));		        
  			        k++;
  			    } 		       
 		  }   
 		  store.removeAll();
	  	  store.add(grid1Data); 
		}
		function getMedicineById1(record,index){
  		var aac001=document.all.aac001.value;
  		var ake002;
    	ake002=record.data.ake002;
    	document.all.ake002.value=ake002;
    	var aaz231;
    	aaz231=record.data.aaz231;
    	document.all.aaz231.value=aaz231;
  		var eiDTO = {};
  		eiDTO.aac001=document.all.aac001.value;
  		eiDTO.ake001=record.data.ake001;
  		eiDTO.aae031=document.all.aae031.value;
  		
  		//根据拼音简码获取药品信息
  		getMedicineById(eiDTO,getMedicineByIdSuccess,'');
  	}
  	function getMedicineByIdSuccess(response){
     	var kc24ListStore=Ext.getCmp("grid1").store.data;
     	var kc24ListData=response.data;
     	var ake004=response.data.ake004;
     	var rowItem=kc24ListStore.itemAt(document.all.rowId.value);
     	rowItem.beginEdit();
     	rowItem.set('aka020',document.all.ake002.value);
     	rowItem.set('ake001',response.data.ake001);
  		rowItem.set('aka074',response.data.aka074);
  		rowItem.set('aka052',response.data.aka052);
  		rowItem.set('aka068',response.data.aka068);
  		rowItem.set('aka069',response.data.aka069);
	  	rowItem.set('aaz231',response.data.aaz231);
	  	rowItem.set('djxe',response.data.djxe);
	  	rowItem.set('eke010',response.data.eke010);
	  	rowItem.set('aka063',response.data.aka063);
	  	rowItem.set('aka065',response.data.aka065);	
	  	rowItem.set('ake003',response.data.ake003);
	  	rowItem.set('aka070',response.data.aka070);
	  	rowItem.set('aae019',0);
	  	rowItem.set('eke023',0);
  		rowItem.set('eke024',0);
  		rowItem.set('费用分组',0);
       	rowItem.set('aka069',response.data.aka069);
  		rowItem.endEdit();
  	}
  	 function queryExpItem1(e){
  		var kc24ListStore=Ext.getCmp("grid1").store.data;
	    var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var aka068_grid = rowData.get('aka068'); 
        var aka069_grid = rowData.get('aka069');
        var jkzfbl_grid = rowData.get('jkzfbl');
        var djxe_grid = rowData.get('djxe');
 		var length = grid.store.data.length;
        	if((row+1) == length){
        if(field=='aae013'){//备注
        	var aae031=document.all.aae031.value;
  			var date1 = aae031;
			var yy = date1.toString().substr(0,4);
			var mm= date1.toString().substr(5,2);
			var dd= date1.toString().substr(8,2);
			var sysdate=yy+mm+dd;
        	odin.addGridRowData('grid1',{aka020:'',ake001:'',aka063:'',aka074:'',aka070:'',aka052:'',aka068:'',akc226:'',aae019:'',aka069:'',zfbl:'',zffy:'',akc268:'',aka070:'' ,eke023:'',eke024:'',ake007:sysdate,akc268:'',eke022:'',aae013:'',akc401:'',akc402:'',费用分组:0});
        }
        if(field=='akc226'){//数量
        	var aae031=document.all.aae031.value;
  			var date1 = aae031;
			var yy = date1.toString().substr(0,4);
			var mm= date1.toString().substr(5,2);
			var dd= date1.toString().substr(8,2);
			var sysdate=yy+mm+dd;
        	odin.addGridRowData('grid1',{aka020:'',ake001:'',aka063:'',aka074:'',aka070:'',aka052:'',aka068:'',akc226:'',aae019:'',aka069:'',zfbl:'',zffy:'',akc268:'',aka070:'' ,eke023:'',eke024:'',ake007:sysdate,akc268:'',eke022:'',aae013:'',akc401:'',akc402:'',费用分组:0});
        }
        	}
       if(field=='akc226'||field=='aka068'){//单价
       		var akc226_grid = rowData.get('akc226');
       		if(djxe_grid==0){
        		kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round(akc226_grid*aka068_grid,4));
        		var a = akc226_grid*aka068_grid;
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc228',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('eke022',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc268',0);
        	}
			if(aka068_grid<=djxe_grid){
        		kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round(akc226_grid*aka068_grid,4));
        		var a = akc226_grid*aka068_grid;
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc228',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('eke022',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc268',0);    	}
        	if(aka068_grid>djxe_grid&&djxe_grid!=0){
        		kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round(akc226_grid*aka068_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc228',odin.round((((akc226_grid*aka068_grid)-(aka068_grid-djxe_grid)*akc226_grid))*aka069_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('eke022',odin.round((((akc226_grid*aka068_grid)-(aka068_grid-djxe_grid)*akc226_grid))*aka069_grid+(aka068_grid-djxe_grid)*akc226_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc268',odin.round((aka068_grid-djxe_grid)*akc226_grid,4));
        	}  		
  		}else{
            return;
        }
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
        document.all.rowId.value=row;
	}
function doCount(){
		canCount = true;
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
 
    	var alc178s = 0;//器具费用
    	var elc006s = 0;//自费费用
    	var elc007s = 0;//实际报销费用
    	var benefitListStore = Ext.getCmp("grid1").store;
    	var listData=new Array();
    	var i=0;
		var j=0; 
		for(i=0;i<benefitListStore.data.length;i++){  
    		var ake001 = benefitListStore.data.itemAt(i).get('ake001');
    		if(ake001 != null && ake001 != ""){
    			var aae019 = benefitListStore.data.itemAt(i).get('aae019');
    			var akc228 = benefitListStore.data.itemAt(i).get('akc228');
    			if(aae019==null || aae019=="" || aae019==0){
    				canCount = false;
    			}
	  			listData[j]=new Ext.data.Record({});
	  			listData[j].data.check=benefitListStore.data.itemAt(i).get('check');
				listData[j].data.aka020=benefitListStore.data.itemAt(i).get('aka020');
				listData[j].data.ake001=benefitListStore.data.itemAt(i).get('ake001');
				listData[j].data.aka063=benefitListStore.data.itemAt(i).get('aka063');
				listData[j].data.aka074=benefitListStore.data.itemAt(i).get('aka074');
				listData[j].data.aka070=benefitListStore.data.itemAt(i).get('aka070');
				listData[j].data.aka052=benefitListStore.data.itemAt(i).get('aka052');
				listData[j].data.aka068=benefitListStore.data.itemAt(i).get('aka068');
				listData[j].data.akc226=benefitListStore.data.itemAt(i).get('akc226');
				listData[j].data.aae019=benefitListStore.data.itemAt(i).get('aae019');
				listData[j].data.aka069=benefitListStore.data.itemAt(i).get('aka069');
				listData[j].data.aae013=benefitListStore.data.itemAt(i).get('aae013');
				listData[j].data.eke023=benefitListStore.data.itemAt(i).get('eke023');
				listData[j].data.eke024=benefitListStore.data.itemAt(i).get('eke024');
				listData[j].data.aaz231=benefitListStore.data.itemAt(i).get('aaz231');
				listData[j].data.aka063=benefitListStore.data.itemAt(i).get('aka063');
				listData[j].data.aka065=benefitListStore.data.itemAt(i).get('aka065');
				listData[j].data.ake003=benefitListStore.data.itemAt(i).get('ake003');
				listData[j].data.eke010=benefitListStore.data.itemAt(i).get('eke010');
				listData[j].data.djxe=benefitListStore.data.itemAt(i).get('djxe');
				listData[j].data.ake007=benefitListStore.data.itemAt(i).get('ake007');
				listData[j].data.akc228=benefitListStore.data.itemAt(i).get('akc228');
				listData[j].data.akc268=benefitListStore.data.itemAt(i).get('akc268');
		  		listData[j].data.eke022=benefitListStore.data.itemAt(i).get('eke022');
		  		listData[j].data.akc401=benefitListStore.data.itemAt(i).get('akc401');
  			    listData[j].data.akc402=benefitListStore.data.itemAt(i).get('akc402');
		  		listData[j].data.费用分组=benefitListStore.data.itemAt(i).get('费用分组');
//		  		if(benefitListStore.data.itemAt(i).get('ake003')==1 && benefitListStore.data.itemAt(i).get('aka063')==400){
		  			elc007s=parseFloat(elc007s)+parseFloat(aae019)-parseFloat(akc228);
		  			alc178s=parseFloat(alc178s)+parseFloat(aae019);
//		  		}
		  		elc006s = parseFloat(elc006s) + parseFloat(akc228);
		  		j++;		
		  	}	
		}
		benefitListStore.removeAll();
	    benefitListStore.add(listData); 
	    document.all.elc007.value = Math.round(parseFloat(elc007s)*100)/100;
	    document.all.elc006.value = Math.round(parseFloat(elc006s)*100)/100;
	    document.all.alc178.value = Math.round(parseFloat(alc178s)*100)/100;
	    if(!canCount){
	    	alert("费用明细中存在金额为0的项目！");
	    	canSave=false;
	    	return;
	    }
		canSave=true;
}

function save(){
	var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
    	
    	if(!canSave){
			alert("请先点击[计算]按钮计算费用！");
			return;
		}
		if(!confirm("是否保存?"+"\n"+"继续操作点 “确定”")){
	      	return;
	    }	
    		odin.getGridJsonData("grid1");
		    odin.submit(adisfrom,doSuccess,null); 
		
}

	function doSuccess(response){
  		odin.alert("保存成功",other);
  	}
    
    function other(){
    odin.reset(); 
    }

