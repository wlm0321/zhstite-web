	function findPersonInfo(response){
		document.all.aac001.value = response.aac001;
		document.all.eac001.value = response.eac001;
		document.all.aac003.value = response.aac003;
		var aac001=document.all.aac001.value;
		if(MDParam.param2=='1')
			findpersonoldinfo(aac001,findpersonoldinfoSuccess,null);
	}
	
	function findpersonoldinfoSuccess(response)
	{
		var collectStore=Ext.getCmp("ic53").store;
  		var collectData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			collectData[i]=new Ext.data.Record({});
  			collectData[i].data.check=false;
  			var aae003=response.data[i].aae003.toString();
            collectData[i].data.year=aae003.substr(0,4);
            collectData[i].data.flag="";
            collectData[i].data.aaz118=response.data[i].aaz118;
            collectData[i].data.aaa119=response.data[i].aaa119;
            collectData[i].data.ezd001=response.data[i].ezd001;
            collectData[i].data.aaz117=response.data[i].aaz117;
            collectData[i].data.aaz159=response.data[i].aaz159;
            collectData[i].data.aac001=response.data[i].aac001;
            collectData[i].data.aae058=response.data[i].aae058; 
            collectData[i].data.aae021=response.data[i].aae021;	
            collectData[i].data.aae023=response.data[i].aae023; 
            collectData[i].data.aae025=response.data[i].aae025;
            collectData[i].data.aae027=response.data[i].aae027;
            collectData[i].data.aae029=response.data[i].aae029;
            collectData[i].data.aaz223=response.data[i].aaz223;
            collectData[i].data.eaz058=response.data[i].eaz058;
            collectData[i].data.aae003=response.data[i].aae003;
            collectData[i].data.aic020=response.data[i].aic020;
            collectData[i].data.eac003=response.data[i].eac003;
            collectData[i].data.eic004=response.data[i].eic004;
            collectData[i].data.aaa097=response.data[i].aaa097;
            collectData[i].data.aaz002=response.data[i].aaz002;
            collectData[i].data.aaz116=response.data[i].aaz116;
            collectData[i].data.aae228=response.data[i].aae228;
            collectData[i].data.eac074=response.data[i].eac074;
  		} 
  		collectStore.removeAll();
  		collectStore.add(collectData);    
	}
	
	function clear(){
		odin.reset();
	}
	
	function save(){
		var aac001=document.all.aac001.value;
		odin.ext.getCmp('ic53').stopEditing();
    	odin.getGridJsonData("ic53");
		if(aac001!=''&&aac001!=null)
			odin.submit(document.oldaccountadjustForm, saveSucc, null);
		else
		{
			alert('请选择人员');
			return false;
		}
	}
	
	function saveSucc(){
		alert("保存成功");
		odin.reset();
	}
	var row;
   function updateFlag(e){
        var store = e.grid.store;
        var data = store.data;
        var record = e.record;
        var field = e.field;//变更列列名
        var originalValue = e.originalValue;//变更前的值
        var value = e.value;//变更后的值
        row = e.row;
        var column = e.column;//第几列
        var cancel = e.cancel;
        var rowData = store.getAt(row);
    	var aae021=rowData.get('aae021');//单位应缴划账金额
    	var aae023=rowData.get('aae023');//个人应缴划账金额
    	var aae025=rowData.get('aae025');//财政应拨款划账户金额
    	var aae027=rowData.get('aae027');//个帐应缴统筹划账户金额
    	var aae029=rowData.get('aae029');//其他来源二应缴划账户金额
    	
    	if(field=='aae228')
    	{
    		value=value.replace(/\s|\-/g, "");//去掉所有空格及"-";
    		if(value.length<8&&value.length>6)
    		{
    			alert('到账日期输入格式不对，手动输时正确的格式为『19841028』！');
    			return false;
    		}
    		else
    			data.itemAt(row).set('aae228',value);
    	}
    	
    	var aae058=rowData.get('aae058');//总金额
        if(field=='aae021'||field=='aae023'||field=='aae025'||
	        field=='aae027'||field=='aae029')
        {
        	aae058=(aae058*100+value*100-originalValue*100)/100;
        	data.itemAt(row).set('aae058',aae058);
        	data.itemAt(row).set('flag','update');
        }
      	var sel_data;
      	//alert(odin.cueSelectArrayData);
		if (odin.cueSelectArrayData.length > 0) {
			eval("window." + field + "_select = odin.cueSelectArrayData; ");
		}
		//alert(eval("window." + field + "_select = odin.cueSelectArrayData; "));
        if(eval("window."+field+"_select")){
            sel_data  = eval(field+"_select");
            //alert(sel_data);
            for(i=0;i<sel_data.length;i++){
                if(sel_data[i][1] == value){
            //alert(sel_data[i][1]);//value
            //alert(sel_data[i][0]);//key
                    data.itemAt(row).set(field,sel_data[i][0]);
                    break;
                }
            }
        }
        if(originalValue!=value)
        {
        	data.itemAt(row).set('check',true);
        	data.itemAt(row).set('flag','update');
        }
   }
   
   
   
   
   
   
   
   
   
   
   
   
   

