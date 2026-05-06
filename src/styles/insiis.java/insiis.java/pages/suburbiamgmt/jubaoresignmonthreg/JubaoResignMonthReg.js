canSave =false ;

function doSelect(record){
	document.all.aac001.value = record.aac001;
	var aac001 = record.aac001;
	geticn8(aac001,geticn8Succ,null);
	geticnc(aac001,geticncSucc,null);
}
function geticn8Succ(response){
	var gridStore=Ext.getCmp("list2").store;
	var gridData = new Array();
	for(var i=0;i<response.data.length;i++){
				gridData[i]=new Ext.data.Record({});
				gridData[i].data.aac001 = (response.data[i]).aac001;
				gridData[i].data.enc001 = (response.data[i]).enc001;
				gridData[i].data.grzh = (response.data[i]).aae020;
				gridData[i].data.zfbt = (response.data[i]).aae021;
				gridData[i].data.jfbt = (response.data[i]).aae022;				
				gridData[i].data.jfnx = Math.ceil((response.data[i]).aae009/12);
				gridData[i].data.kssj = (response.data[i]).aae007;
				gridData[i].data.jssj = (response.data[i]).aae008;
	}

	gridStore.removeAll();
	gridStore.add(gridData);
	
}


function doReset(){
    	odin.reset();
}

function clear(){
    	odin.reset();
}

function geticncSucc(response){
	var gridStore=Ext.getCmp("list").store;
	var gridData = new Array();
	if(response.data.length > 0){
		for(var i=0;i<response.data.length;i++){
				gridData[i]=new Ext.data.Record({});
				gridData[i].data.enc001 = (response.data[i]).enc001;
				gridData[i].data.aae007 = (response.data[i]).aae007;
				gridData[i].data.aae008 = (response.data[i]).aae008;
				gridData[i].data.aae009 = (response.data[i]).aae009;
				gridData[i].data.aab301 = (response.data[i]).aab301;
				gridData[i].data.eab009 = (response.data[i]).eab009;
				gridData[i].data.eab030 = (response.data[i]).eab030;
				gridData[i].data.aac020 = (response.data[i]).aac020;
				var year=(response.data[i]).aae009/12;
				var month=(response.data[i]).aae009%12;
	 			if (year >= 0){
        			year = Math.floor(year); //返回值为小于等于其数值参数的最大整数值。
    			}else{
        			year = Math.ceil(year); //返回值为大于等于其数字参数的最小整数。
    			}
    			gridData[i].data.year = year+'年'+month+'月'
		}

		gridStore.removeAll();
		gridStore.add(gridData);
	
		
	}
}

function add(){
	odin.addGridRowData('list',{aaz308:0,enc001:'50',aae007:null,aae008:null,aae009:null,aab301:null,eab009:null,eab030:null,aac020:null});
}
function save1(){
	document.all.flag.value='1';
	odin.getGridJsonData("list");
	
	odin.submit(document.jubaoresignmonthregform,saveSucc,null);
}

function save(){
	document.all.flag.value='2';
	odin.getGridJsonData("list");
	
	odin.submit(document.jubaoresignmonthregform,saveSucc,null);
}

function saveSucc(){
	alert("保存成功！");
	odin.reset();
}


function calc(e) {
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
        

     	var column = e.column;
     	var rowData = grid.store.getAt(row);
		aae007 = rowData.get("aae007");
		aae008 = rowData.get("aae008");
		if(aae007 >= 190001 && aae008 >= 190001){
			var aae009 = (parseInt(aae008/100)*12+aae008%100) - (parseInt(aae007/100)*12+aae007%100) + 1;
	  		odin.ext.getCmp('list').store.data.itemAt(row).set('aae009',aae009);
	  		var year=aae009/12;
			var month=aae009%12;
	 		if (year >= 0){
        		year = Math.floor(year); //返回值为小于等于其数值参数的最大整数值。
    		}else{
        		year = Math.ceil(year); //返回值为大于等于其数字参数的最小整数。
    		}
			odin.ext.getCmp('list').store.data.itemAt(row).set('year',year+'年'+month+'月');
		}
		

}


