    var canSave = false;  
    function eac061Change(){
    	var eac061 = document.all.eac061.value;
    	if(eac061.length != 6){
    		alert("请输入正确格式的时间！例如：200805");
    		document.all.eac061.value = "";
    		return;
    	}
    	canSave = false;
    }
     function eac062Change(){
    	var eac062 = document.all.eac062.value;
    	if(eac062.length != 8){
    		alert("请输入正确格式的时间！例如：20080501");
    		document.all.eac062.value = "";
    		return;
    	}
    	canSave = false;
    }
     function doSelect(record){
     	var eac061 = 1;
     	document.all.aac001.value=record.aac001;
     	var aac001=record.aac001;
     	checkpeople(aac001,checkpeoplesuc,null);
     	Countyearm(eac061,Countyearmsuc,null);
     	selectGird(document.all.aac001.value,document.all.eac061.value,document.all.year_m.value,setGrid1,null);
     }
     function seleGrid1(){
     	selectGird(document.all.aac001.value,document.all.eac061.value,document.all.year_m.value,setGrid1,null);
     }
     function setGrid1(response){
     	var gridStort= Ext.getCmp('grid1').store;
		var grid1Data=new Array();
		var i=0;
		while(i<response.data.length){ 
			grid1Data[i]=new Ext.data.Record({});
			grid1Data[i].data.aac001=response.data[i].aac001;
			grid1Data[i].data.money_s=response.data[i].money_s;
			grid1Data[i].data.eac046=response.data[i].eac046;
			grid1Data[i].data.year_s=response.data[i].year_s;
			grid1Data[i].data.year_m=response.data[i].year_m;
			grid1Data[i].data.eac061=response.data[i].eac061;
			grid1Data[i].data.eac062=response.data[i].eac062;
			grid1Data[i].data.aae079=response.data[i].aae079;
			grid1Data[i].data.aae013=response.data[i].aae013;
			i++;
			}
	    gridStort.removeAll();
		gridStort.add(grid1Data);
     }
      function checkpeoplesuc(response){
      	if(response.data==0){
      		alert("该人员不是居保人员");
      		odin.reset();
      	}
//      	selectGird(document.all.aac001.value,document.all.eac061.value,document.all.year_m.value,setGrid1,null);
      }
      
       function aftereditor(e)
    {
    	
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
             	rowData.set('money_s',rowData.get('money_s'));
             	rowData.set('eac061',rowData.get('eac061'));
             	rowData.set('eac046',rowData.get('eac046'));
             	rowData.set('eac062',rowData.get('eac062'));
             	rowData.set('aae079',rowData.get('aae079'));
             	rowData.set('year_s',rowData.get('year_s'));
             	rowData.set('year_m',rowData.get('year_m'));
             	rowData.set('aae013',rowData.get('aae013'));
//    		odin.addGridRowData('grid1',{aac001:'',money_s:'',eac061:'',eac046:'',eac062:'',aae079:'',year_s:'',year_m:'',aae013:''});
        
    	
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
             
             function add(){
             	
       var aac001=document.all.aac001.value;
	   var money_s=document.all.money_s.value; 
	   var eac046=document.all.eac046.value;
	   var year_s=document.all.year_s.value;
	   var year_m=document.all.year_m.value;
	    var date0 = document.all.eac061.value; 
		eac061=date0.replace(/(-)/g,"");
	   var date1 = document.all.eac062.value; 
		eac062=date1.replace(/(-)/g,"");
	   var date2 = document.all.aae079.value;
	   aae079=date2.replace(/(-)/g,"");
        var aae013=document.all.aae013.value;
       

		if(document.all.aac001.value!==null && document.all.aac001.value !==''){
       		odin.addGridRowData('grid1',{aac001:aac001,money_s:money_s,eac061:eac061,eac046:eac046,eac062:eac062,aae079:aae079,year_s:year_s,year_m:year_m,aae013:aae013});
		}else{
			alert("请增加数据");
			return null;
		}
 	
	    document.all.money_s.value = ''; 
	    document.all.eac046.value = '';
	    document.all.year_s.value = '';
	    document.all.eac061.value = ''; 
	    document.all.eac062.value = ''; 
		document.all.aae013.value = '';
    			}
    			
    			
       function del(){
  var store = Ext.getCmp('grid1').store;
	var grid1Data=new Array();
	var i=0;
	while(i<store.data.length-1){ 
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.aac001=store.data.itemAt(i).get('aac001');
		grid1Data[i].data.money_s=store.data.itemAt(i).get('money_s');
		grid1Data[i].data.eac046=store.data.itemAt(i).get('eac046');
		grid1Data[i].data.year_s=store.data.itemAt(i).get('year_s');
		grid1Data[i].data.year_m=store.data.itemAt(i).get('year_m');
		grid1Data[i].data.eac061=store.data.itemAt(i).get('eac061');
		grid1Data[i].data.eac062=store.data.itemAt(i).get('eac062');
		grid1Data[i].data.aae079=store.data.itemAt(i).get('aae079');
		grid1Data[i].data.aae013=store.data.itemAt(i).get('aae013');
		i++;
	}

	    store.removeAll();
		store.add(grid1Data);

    }
    function modify(){
    	var gridItemStore=Ext.getCmp("grid1").store;
		var count=0;
		var j=0;
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')==true){
				count=count+1;
	 			j=i;
			}else{
				odin.ext.getCmp('grid1').store.data.itemAt(i).set('check',false);
			}
			}
			if(count>1){
				alert("一次只能修改一条");
			}
			if(count<1){
				alert("请选择一条修改");
			}
		var aa=odin.ext.getCmp('grid1').store.data.itemAt(j);
		document.all.money_s.value=aa.get("money_s");
		document.all.eac061.value=aa.get("eac061");
		document.all.aae013.value=aa.get("aae013");
		document.all.eac046.value=aa.get("eac046");
		document.all.eac062.value=aa.get("eac062");
		document.all.aae079.value=aa.get("aae079");
		document.all.year_s.value=aa.get("year_s");
		document.all.year_m.value=aa.get("year_m");
		odin.ext.getCmp('grid1').store.remove(odin.ext.getCmp('grid1').store.getAt(j));
		var store = Ext.getCmp('grid1').store;
		var grid1Data=new Array();
		var i=0;
		while(i<store.data.length){ 
			grid1Data[i]=new Ext.data.Record({});
			grid1Data[i].data.aac001=store.data.itemAt(i).get('aac001');
			grid1Data[i].data.money_s=store.data.itemAt(i).get('money_s');
			grid1Data[i].data.eac046=store.data.itemAt(i).get('eac046');
			grid1Data[i].data.year_s=store.data.itemAt(i).get('year_s');
			grid1Data[i].data.year_m=store.data.itemAt(i).get('year_m');
			grid1Data[i].data.eac061=store.data.itemAt(i).get('eac061');
			grid1Data[i].data.eac062=store.data.itemAt(i).get('eac062');
			grid1Data[i].data.aae079=store.data.itemAt(i).get('aae079');
			grid1Data[i].data.aae013=store.data.itemAt(i).get('aae013');
			i++;
			}
		store.removeAll();
		store.add(grid1Data);
    }
    function doCount(){
    	var eac061 = document.all.eac061.value;
    	var eac062 = document.all.eac062.value;
    	var money_y=document.all.year_m.value;
    	var money_s=document.all.money_s.value;
    	var eac046=document.all.eac046.value;
    	var aae079 = document.all.aae079.value;
    	
    	if(money_s==null||money_s==""){
    		alert("请先输入金额");
    		return false;
    	}
    	if(document.all.eac061.value==null||document.all.eac061.value==""){
    		alert("请先输入折算年月");
    		return false;
    	}if(document.all.eac062.value==null||document.all.eac062.value==""){
    		alert("请先输入农保参保时间");
    		return false;
    	}
    	
   doCountm(eac062,money_s,doCountmsuc,null);
    	canSave=true;
    }
   
    
    function doCountmsuc(response){
    	
    	document.all.eac046.value=response.data;
    	var eac046=document.all.eac046.value;
    	var money_y=document.all.year_m.value;
    	if(parseFloat(eac046)%parseFloat(money_y)!=0){
    			
    		 var year=Math.floor(parseFloat(eac046)/parseFloat(money_y))+1;
    		if(year>15){
    			document.all.year_s.value="180";
    		}else{
    			document.all.year_s.value=year*12;
    		}
    		
    	}else{
    		var year=Math.floor(parseFloat(eac046)/parseFloat(money_y));
    	if(year>15){
    			document.all.year_s.value="";
    		}else{
    			document.all.year_s.value=year*12;
    		}
    	}
    }
    function Countyearmsuc(response){
    	document.all.year_m.value=response.data.aae180_upper*response.data.aaa041;
    	document.all.year_m.value="920";
    }
      
  	function save(response){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
/*		if(!canSave){
			alert("请先点击[计算]按钮计算待遇！");
			return;
		}*/
  		
  		odin.ext.getCmp('grid1').stopEditing(); 
      	odin.getGridJsonData("grid1"); 
     	var ab02Store=Ext.getCmp("grid1").store;
  		var ab02Data=new Array(ab02Store.data.length);
  		if(ab02Store.data.length==0){
  			alert("为空，请不要点击保存");
  			return false;
  		}
  			
     	odin.submit(document.jbRuralOldageTransferForm,doSuccess,null);
		
	}
       function doReset(){
    	odin.reset();
    }
    function doSuccess(response){
    	alert("保存成功");
    	print(response.data);
    	odin.reset();
    }
      function print(aaz002){
      	if(confirm("是否打印？")){
			odin.billPrint("JX01010117","","aaz002 "+aaz002,true);
		
			
		}
      }

