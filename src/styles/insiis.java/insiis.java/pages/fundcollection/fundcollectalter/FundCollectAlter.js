/**
 * 人员缴费明细调整
 * @author 金光亮
 */
    var aab004;
    //////////////////////获取人员信息///////////////////////////
    function getPersonInfo(response){
    	document.all.aac001.value=response.aac001;
    	document.all.aac001_p.value=response.aac001;
    	document.all.eac001.value=response.eac001;
    	document.all.aae135.value=response.aae135;
    	checkeFundCollectIsAudit(response.aac001,checkeFundCollectIsAuditSuccess,checkeFundCollectIsAuditFail,true,true);
    }
    function checkeFundCollectIsAuditSuccess(response){
    	
    }
    function checkeFundCollectIsAuditFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
	function openAlterWindow(){
	    Ext.getCmp('mygroupBox1').show();
	    //Ext.getCmp('aae079').hide();
	    //document.all('choose').style.display="none";
		odin.showWindowWithSrc('query',contextPath+"/pages/fundcollection/fundcollectalter/OpenQueryWindow.jsp");
	}
 
	function openInsertWindow(){
	    Ext.getCmp('mygroupBox1').hide();
		odin.showWindowWithSrc('insert',contextPath+"/pages/fundcollection/fundcollectalter/OpenInsertWindow.jsp");
	}  

	function openDeleteWindow(){
	    Ext.getCmp('mygroupBox1').hide();
		odin.showWindowWithSrc('delete',contextPath+"/pages/fundcollection/fundcollectalter/OpenDeleteWindow.jsp");
	}  	
	function insertInsureCollectInfo(aac001,aae140,aic020,aaz289,
		aab033,aae041,aae042,eac002,aae078,aaa115){
		var aac001s=document.all.aac001.value;
		getPersonFundCollectInfoByManualInsert(aac001s,aae140,aic020,aaz289,
		aab033,aae041,aae042,eac002,aae078,aaa115,getPersonFundCollectInfoByManualInsertSucc,null,true,true);
	} 
	
	///////////////////////获取人员的应征明细/////////////////////////////
	function getInsureCollectInfos(aac001,aae140,aae078,aae003beg,aae003end){
		
   		odin.loadDataForSelectStore('aaz289','AAZ289',aae140,null,true);
        getPersonFundCollectInfo(aac001,aae140,aae078,aae003beg,aae003end,getPersonFundCollectInfoSucc,null,true,true);		
	}
 
    function getPersonFundCollectInfoSucc(response){
  		var collectStore=Ext.getCmp("grid3").store;
  		var collectData=new Array(response.data.ac43Lst.length);
  		for(var i=0;i<response.data.ac43Lst.length;i++){
  			collectData[i]=new Ext.data.Record({});
  			collectData[i].data.check=false;
            collectData[i].data.year=response.data.ac43Lst[i].year;
            collectData[i].data.flag="";
            collectData[i].data.aaa027=response.data.ac43Lst[i].aaa027;
            collectData[i].data.aaz157=response.data.ac43Lst[i].aaz157;
            collectData[i].data.aae140=response.data.ac43Lst[i].aae140;
            collectData[i].data.ezd001=response.data.ac43Lst[i].ezd001;
            collectData[i].data.aae002=response.data.ac43Lst[i].aae002;
            collectData[i].data.aae003=response.data.ac43Lst[i].aae003;
            collectData[i].data.aic020=response.data.ac43Lst[i].aic020;
            collectData[i].data.eac002=response.data.ac43Lst[i].eac002;
            collectData[i].data.eac003=response.data.ac43Lst[i].eac003;
            collectData[i].data.aae058=response.data.ac43Lst[i].aae058; 
            collectData[i].data.aae020=response.data.ac43Lst[i].aae020;
            collectData[i].data.aae022=response.data.ac43Lst[i].aae022;
            collectData[i].data.aae021=response.data.ac43Lst[i].aae021;	
            collectData[i].data.aae023=response.data.ac43Lst[i].aae023;       
            collectData[i].data.aae024=response.data.ac43Lst[i].aae024;
            collectData[i].data.aae025=response.data.ac43Lst[i].aae025;
            collectData[i].data.aae026=response.data.ac43Lst[i].aae026;
            collectData[i].data.aae027=response.data.ac43Lst[i].aae027;
            collectData[i].data.aae028=response.data.ac43Lst[i].aae028;
            collectData[i].data.aae029=response.data.ac43Lst[i].aae029;
            collectData[i].data.aab001=response.data.ac43Lst[i].aab001;
            collectData[i].data.aab004=response.data.ac43Lst[i].aab004;
            collectData[i].data.aae078=response.data.ac43Lst[i].aae078;
            collectData[i].data.aaa115=response.data.ac43Lst[i].aaa115;
            collectData[i].data.aaz001=response.data.ac43Lst[i].aaz001;
            /*
            var aae079=response.data.ac43Lst[i].aae079;
            aae079=aae079.aae047=aae047.replace(/\s|\-/g, "");//去掉所有空格及"-"
            var time=new Date(aae079);
            collectData[i].data.aae079=time;
            * */
            var aae079=response.data.ac43Lst[i].aae079;
            if(aae079!=null&&aae079!=''){
	            aae079=aae079.replace(/\s|\-/g, "");//去掉所有空格及"-"
	            collectData[i].data.aae079=aae079.substr(0,8);
            }
            else
            	collectData[i].data.aae079='';
            collectData[i].data.aaz223=response.data.ac43Lst[i].aaz223;
            collectData[i].data.aab033=response.data.ac43Lst[i].aab033;
            collectData[i].data.aaz289=response.data.ac43Lst[i].aaz289;
  		} 
  		collectStore.removeAll();
  		collectStore.add(collectData);  
  		
  		document.all.aae078.value='';
  		document.all.aae079.value='';  
   }  
   
   ///////////////////////获取人员要删除的应征明细/////////////////////////////
   function getInsureCollectInfo2(aac001,aae140,aae078,aae003beg,aae003end){
        getPersonFundCollectInfo(aac001,aae140,aae078,aae003beg,aae003end,getPersonFundCollectInfoSucc2,null,true,true);		
   }
   
    function getPersonFundCollectInfoSucc2(response){
  		var collectStore=Ext.getCmp("grid3").store;
  		var collectData=new Array(response.data.ac43Lst.length);
  		var k=0;
  		for(var i=0;i<response.data.ac43Lst.length;i++){
  			collectData[i]=new Ext.data.Record({});
  			if(response.data.ac43Lst[i].eac002!='4')
  				collectData[i].data.check=true;
  			else
  				collectData[i].data.check=false;;
            collectData[i].data.year=response.data.ac43Lst[i].year;
            collectData[i].data.flag="delete";	
            collectData[i].data.aaz157=response.data.ac43Lst[i].aaz157;
            collectData[i].data.aae140=response.data.ac43Lst[i].aae140;	
            collectData[i].data.ezd001=response.data.ac43Lst[i].ezd001;	
            collectData[i].data.aae002=response.data.ac43Lst[i].aae002;
            collectData[i].data.aae003=response.data.ac43Lst[i].aae003;
            collectData[i].data.aic020=response.data.ac43Lst[i].aic020;
            collectData[i].data.eac003=response.data.ac43Lst[i].eac003;	
            collectData[i].data.aae058=response.data.ac43Lst[i].aae058;	  
            collectData[i].data.aae020=response.data.ac43Lst[i].aae020;	
            collectData[i].data.aae022=response.data.ac43Lst[i].aae022;
            collectData[i].data.aae021=response.data.ac43Lst[i].aae021;	 	
            collectData[i].data.aae023=response.data.ac43Lst[i].aae023;	        
            collectData[i].data.aae024=response.data.ac43Lst[i].aae024;	
            collectData[i].data.aae025=response.data.ac43Lst[i].aae025;	
            collectData[i].data.aae026=response.data.ac43Lst[i].aae026;	
            collectData[i].data.aae027=response.data.ac43Lst[i].aae027;	
            collectData[i].data.aae028=response.data.ac43Lst[i].aae028;	
            collectData[i].data.aae029=response.data.ac43Lst[i].aae029;	 
            collectData[i].data.aab001=response.data.ac43Lst[i].aab001;
            collectData[i].data.aab004=response.data.ac43Lst[i].aab004;
            collectData[i].data.aae078=response.data.ac43Lst[i].aae078;
            if(response.data.ac43Lst[i].aae078=='1'||response.data.ac43Lst[i].aae078=='9')
            	k++;	
            collectData[i].data.aaa115=response.data.ac43Lst[i].aaa115;
            /*
            var aae079=response.data.ac43Lst[i].aae079;
            aae079=aae079.replace(/-/, "/");
            var time=new Date(aae079);
            collectData[i].data.aae079=time;
            */
            var aae079=response.data.ac43Lst[i].aae079;
            if(aae079!=null&&aae079!=''){
	            aae079=aae079.replace(/\s|\-/g, "");//去掉所有空格及"-"
	            collectData[i].data.aae079=aae079.substr(0,8);
            }
            else
            	collectData[i].data.aae079='';
            collectData[i].data.aaz223=response.data.ac43Lst[i].aaz223;
            collectData[i].data.eac002=response.data.ac43Lst[i].eac002;
            collectData[i].data.aab033=response.data.ac43Lst[i].aab033;
            collectData[i].data.aaz289=response.data.ac43Lst[i].aaz289;
  		} 
  		collectStore.removeAll();
  		collectStore.add(collectData);
  		if(k>0)
  			odin.confirm('存在已到账的缴费记录，若此记录可以核销，点击"确定";否则点击"取消"',doother2,"提示");
   }  
   function doother(btn)
   {
	   	if(btn=="ok")
	  			return true;
	    else{
	    	var data=Ext.getCmp('grid3').store.data;
	    	for(var i=0;i<data.length;i++){
	    		if(data.itemAt(i).get('aae078')=='1'||data.itemAt(i).get('aae078')=='9')
	    			data.itemAt(i).set('check',false);
	    	}
	    }
   }
      
   ///////////////////////获取需要增加的应征明细//////////////////////////
   function getPersonFundCollectInfoByManualInsertSucc(response){
  		var collectStore=Ext.getCmp("grid3").store;
  		/*
  		var collectData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			collectData[i]=new Ext.data.Record({});
  			collectData[i].data.check=true;
            collectData[i].data.flag="insert";
            collectData[i].data.year=response.data[i].year;
            collectData[i].data.aaz157=response.data[i].aaz157;
            collectData[i].data.aae140=response.data[i].aae140;	
            collectData[i].data.ezd001=response.data[i].ezd001;	
            collectData[i].data.aae002=response.data[i].aae002;
            collectData[i].data.aae003=response.data[i].aae003;
            collectData[i].data.aic020=response.data[i].aic020;
            collectData[i].data.eac003=response.data[i].eac003;	
            collectData[i].data.aae058=response.data[i].aae058;	  
            collectData[i].data.aae020=response.data[i].aae020;	
            collectData[i].data.aae022=response.data[i].aae022;
            collectData[i].data.aae021=response.data[i].aae021;	 	
            collectData[i].data.aae023=response.data[i].aae023;	        
            collectData[i].data.aae024=response.data[i].aae024;	
            collectData[i].data.aae025=response.data[i].aae025;	
            collectData[i].data.aae026=response.data[i].aae026;	
            collectData[i].data.aae027=response.data[i].aae027;	
            collectData[i].data.aae028=response.data[i].aae028;	
            collectData[i].data.aae029=response.data[i].aae029;	 
            collectData[i].data.aab004=response.data[i].aab004;
            collectData[i].data.aae078=response.data[i].aae078;	
            collectData[i].data.aaa115=response.data[i].aaa115;
            var aae079=odin.Ajax.formatDateTime(response.data[i].aae079);
            aae079=aae079.replace(/-/, "/");
            //alert(aae079);
            var time=new Date(aae079);
            //alert(time);
            collectData[i].data.aae079=time;
            collectData[i].data.aae079=response.data[i].aae079;
            collectData[i].data.aaz223=response.data[i].aaz223;
            collectData[i].data.eac002=response.data[i].eac002;
            collectData[i].data.aab033=response.data[i].aab033;
            collectData[i].data.aaz289=response.data[i].aaz289;
  		} 
  		* */
  		collectStore.removeAll();
  		//collectStore.add(collectData);   
  		collectStore.add(response);    	    
   }
   
   ///////////////////////更新标记//////////////////////////// 
   var row;
   function updateFlag(e){
        var store = e.grid.store;
        var data = store.data;
        var record = e.record;
        var field = e.field;//变更列列名
        var originalValue = e.originalValue;//变更前的值
        //alert(originalValue);
        var value = e.value;//变更后的值
        //alert(value);
        row = e.row;
        var column = e.column;//第几列
        var cancel = e.cancel;
        var rowData = store.getAt(row);
    	var aae020=rowData.get('aae020');//单位应缴金额
    	var aae021=rowData.get('aae021');//单位应缴划账金额
    	var aae022=rowData.get('aae022');//个人应缴金额
    	var aae023=rowData.get('aae023');//个人应缴划账金额
    	var aae024=rowData.get('aae024');//财政应拨款金额
    	var aae025=rowData.get('aae025');//财政应拨款划账户金额
    	var aae026=rowData.get('aae026');//个帐应缴统筹金额
    	var aae027=rowData.get('aae027');//个帐应缴统筹划账户金额
    	var aae028=rowData.get('aae028');//其他来源二应缴金额
    	var aae029=rowData.get('aae029');//其他来源二应缴划账户金额
    	var aae058=rowData.get('aae058');//总金额
        if(field=='aae020'||field=='aae022'||field=='aae024'||field=='aae026'||field=='aae028')
        {
        	aae058=(aae058*100+value*100-originalValue*100)/100;
        	data.itemAt(row).set('aae058',aae058);
        }
      	var sel_data;
		if (odin.cueSelectArrayData.length > 0) {
			eval("window." + field + "_select = odin.cueSelectArrayData; ");
		}
        if(eval("window."+field+"_select")){
            sel_data  = eval(field+"_select");
            for(i=0;i<sel_data.length;i++){
				if(sel_data[i][1] == value){
                	data.itemAt(row).set(field,sel_data[i][0]);
			        if(originalValue!=sel_data[i][0]&&data.itemAt(row).get('flag')==''){
			        	data.itemAt(row).set('check',true);
			        	data.itemAt(row).set('flag','update');
			        	if(field=='aae078'&&sel_data[i][0]!='0'){
			        		var aae003=data.itemAt(row).get('aae003');
			        		data.itemAt(row).set('aae079',aae003+"01");
			        	}
			        	if(field=='aae079'&&value!=null&&value!=''&&data.itemAt(row).get('aae078')=='0')
			        		data.itemAt(row).set('aae078','1');
			        }
                }
            }
        }
        if(field!='aae078'&&field!='aaa115'&&field!='eac002'&&field!='aaz289'&&field!='aab033'){
        	if(originalValue!=value){
	        	data.itemAt(row).set('check',true);
	        	data.itemAt(row).set('flag','update');
        	}
        }
        if(field=='aab001'){
        	var aab001 = rowData.get('aab001');
        	getAab004(aab001,getAab004Succ,null);
        	
        }
        //alert(data.itemAt(row).get('flag'));
        //alert(data.itemAt(row).get('flag'));
        /*
        grid.store.data.itemAt(row).set('flag','update');
        var aae140 = rowData.get('aae140');
        var aic020 = rowData.get('aic020');
        var eac003 = rowData.get('eac003');
        var aae003 = rowData.get('aae003');
        var aaz157 = rowData.get('aaz157');
        //alert("odin.cueSelectArrayData.length=="+odin.cueSelectArrayData.length);
		if (odin.cueSelectArrayData.length > 0) {
			alert(1);
			eval("window." + field + "_select = odin.cueSelectArrayData; ");
		}
        if(eval("window."+field+"_select")){
        	alert(2);
            sel_data  = eval(field+"_select");
            for(i=0;i<sel_data.length;i++){
                if(sel_data[i][1] == value){
                    grid.store.getAt(row).set(field,sel_data[i][0]);
                }
            }
        }
        if(field=='aic020'){
        	//getPersonFundCollectInfoByManualUpdate(aae140,eac003,aae003,aaz157,aic020,getPersonFundCollectInfoByManualUpdateSucc,null,true,true);
        }
        if(field=='eac003'){
        	//getPersonFundCollectInfoByManualUpdate(aae140,eac003,aae003,aaz157,aic020,getPersonFundCollectInfoByManualUpdateSucc,null,true,true);
        }
        */
   }
   function getAab004Succ(response){
   		aab004 = response.data;
   		odin.ext.getCmp('grid3').store.data.itemAt(row).set('aab004',aab004);
   		odin.ext.getCmp('grid3').store.focus;
   		
   }
   /*
   function getPersonFundCollectInfoByManualUpdateSucc(response){
		var accountinStore=Ext.getCmp("grid3").store;
        accountinStore.data.itemAt(row).set("aae020",response.data.aae020);
        accountinStore.data.itemAt(row).set("aae021",response.data.aae021);
        accountinStore.data.itemAt(row).set("aae022",response.data.aae022);
        accountinStore.data.itemAt(row).set("aae023",response.data.aae023);
        accountinStore.data.itemAt(row).set("aae024",response.data.aae024);
        accountinStore.data.itemAt(row).set("aae025",response.data.aae025);
        accountinStore.data.itemAt(row).set("aae026",response.data.aae026);
        accountinStore.data.itemAt(row).set("aae027",response.data.aae027);
        accountinStore.data.itemAt(row).set("aae028",response.data.aae028);
        accountinStore.data.itemAt(row).set("aae029",response.data.aae029);	
        accountinStore.data.itemAt(row).set("aae058",response.data.aae058);
   }
   * */
   ///////////////////////保存人员缴费信息的修改//////////////////////////////
   function save(){
      	document.all.auflag.value = MDParam.auflag;
      	odin.ext.getCmp('grid3').stopEditing();
   	    odin.getGridJsonData("grid3");
   	    var deleteflag_p=document.all.deleteflag_p.value;
   	    if(deleteflag_p==true){
   	    	document.all.deleteflag.value=true;
   	    	alert(document.all.deleteflag.value);
   	    	return false;
   	    }
   	    odin.submit(document.fundCollectAlterForm_fund,saveSuccess,null);
   }
   function saveSuccess(response){
 	    odin.alert('保存成功',doOther); 
   }
   function doOther(){
 	    odin.reset();
   } 
   function clear(){
   	    odin.reset();
   }
   
	function doRemoveAll(){
	odin.doFilterGridCueData(Ext.getCmp('grid3'),doFilterCheck);	
	}
	
	function doFilterCheck(record,id){
		var check = record.get('check');
    	return check;
	}
	
	function doAddAll(){
		odin.doClearFilter(Ext.getCmp('grid3'));
	}
	
	
   function checkac002(row,col,data,gridname)
   {
   	//alert(row+"-"+col+"-"+data+"-"+gridname);
		document.all.row.value=row;
	   	var data=Ext.getCmp(gridname).store.data;
		var eac002=data.itemAt(row).get('eac002');
		var check=data.itemAt(row).get('check');
   		var aae078=data.itemAt(row).get('aae078');
	   	if(data.itemAt(row).get('flag')=='delete'){
		   	if(eac002=='4')
		   		data.itemAt(row).set('check',false);
		   	else{
			   	if(check==true&&(aae078=='1'||aae078=='9'))
			   		odin.confirm('第'+row+'行是已到账的缴费记录，若此记录可以核销，点击"确定";否则点击"取消"',doother1,"提示");
		   	}
	   	}
   }
   function doother1(btn){
	    var data=Ext.getCmp('grid3').store.data;
	    var row=document.all.row.value;
   		if(btn=="ok")
  			data.itemAt(row).set('check',true);
	    else
	    	data.itemAt(row).set('check',false);
   }
   
   
   function checkAllac002(gridname,dateIndex){
	   	var data=Ext.getCmp(gridname).store.data;
	   	var k=0;
	   	//alert(data.itemAt(0).get('check'));
	   	if(data.itemAt(0).get('flag')=='delete'&&data.itemAt(0).get('check')==true){
		   	for(var i=0;i<data.length;i++){
		   		if(data.itemAt(i).get('aae078')=='1'||data.itemAt(i).get('aae078')=='9')
		   			k++;
		   	}
		   	if(k>0)
		   		odin.confirm('存在已到账的缴费记录，若此记录可以核销，点击"确定";否则点击"取消"',doother2,"提示");
	   	}
   }
   function doother2(btn)
   {
   		var data=Ext.getCmp('grid3').store.data;
   		if(btn=="ok")
   			return true;
  			//data.itemAt(row).set('check',true);
	    else{
	    	var data=Ext.getCmp('grid3').store.data;
		   	for(var i=0;i<data.length;i++){
		   		if(data.itemAt(i).get('aae078')=='1'||data.itemAt(i).get('aae078')=='9')
	    			data.itemAt(i).set('check',false);
		   	}
	    }
   }
   ////根据到账标志变更来变更表格里的到账标志、到账日期
   function changeAae079()
   {
	   	var aae078=document.all.aae078.value;
	   	var aae079=document.all.aae079.value;
	   	var data=Ext.getCmp('grid3').store.data;
	   	if(aae078!=null&&aae078!=''){
			if(aae078!='0'){
	   			for(var i=0;i<data.length;i++){
	   				if(data.itemAt(i).get('aae078')=='0')
						data.itemAt(i).set('aae078',aae078);
					if(aae079==null||aae079==''){
						document.all.choose.checked=true;
						Ext.getCmp('aae079').disable();
					}
	   				var choose=document.all.choose.checked;
					if(choose==true){
						var aae003=data.itemAt(i).get('aae003');
						aae003=aae003.replace(/\s|\-/g, "");
						if(aae003.length==6)
							data.itemAt(i).set('aae079',aae003+"01");
						else
							data.itemAt(i).set('aae079',aae003);
					}
					else{
						aae079=aae079.replace(/\s|\-/g, "");
						data.itemAt(i).set('aae079',aae079);
					}
	        	data.itemAt(i).set('check',true);
	        	data.itemAt(i).set('flag','update');
	   			}
			}
			else{
	   			for(var j=0;j<data.length;j++){
					if(data.itemAt(j).get('aae079')!=''||data.itemAt(j).get('aae079')!=null)
			        	data.itemAt(j).set('aae079','');
					if(data.itemAt(j).get('aae078')!='0')
						data.itemAt(j).set('aae078','0');
		        	data.itemAt(j).set('check',true);
		        	data.itemAt(j).set('flag','update');
	   			}
			}
	   	}
   }
	function chooseAae079()
	{
		var choose=document.all.choose.checked;
		var aae079=document.all.aae079.value;
		var aae078=document.all.aae078.value;
		if(choose==true){
			document.all.aae079.value='';
			odin.ext.getCmp('aae079').disable();
			if(aae078!='0'&&aae078!=''&&aae078!=null)
				changeAae079();
		}
		else{
	   		var date=SysParam.sysdate;
	   		document.all.aae079.value=date.format('Y-m-d'); 
			odin.ext.getCmp('aae079').enable();
			}
	}
   function checkAae079(obj)
   {
	    var data=Ext.getCmp('grid3').store.data;
   		var aae079 = obj.value;
	    if(aae079!=''&&aae079!=null){
			aae079=aae079.replace(/\s|\-/g, "");//去掉所有空格及"-"
	    	if(IsNumeric(aae079)==false){
				alert("到账日期数字字符串不正确，请重新填写!");
				document.all.aae079.value='';
				return false;
			}
	       	if(aae079.length<8){
	           alert("到账日期格式过短，手动输时正确的格式为『19841028』！");
	           document.all.aae079.value="";
	           return false;
	       }
	       doChangeDate(obj);
		   var aae078=document.all.aae078.value;
		   if(aae078!='0'&&aae078!=''&&aae078!=null)
				changeAae079();
	    }
   }
   /////////////数字判断函数IsNumeric()/////////////////
	function IsNumeric(oNum){ 
	  if(!oNum) return false; 
	  var strP= /^[0-9]+.?[0-9]*$/; 
	  if(!strP.test(oNum)) return false; 
	  try{ 
	  if(parseFloat(oNum)!=oNum) return false; 
	  } 
	  catch(ex) 
	  { 
	   return false; 
	  } 
	  return true; 
	}
   
       //////////////对时间格式的控制///////////////////
    function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		date = Date.parseDate(date,'Ymd');
		obj.value = date.format('Y-m-d');
    }
   
   function changeAaz289()
   {
   		var aaz289=document.all.aaz289.value;
   		var data=Ext.getCmp('grid3').store.data;
   		for(var i=0;i<data.length;i++)
   		{
   			data.itemAt(i).set('aaz289',aaz289);
        	data.itemAt(i).set('check',true);
        	data.itemAt(i).set('flag','update');
   		}
   }
   
   
    function changeAaa027()
   {
   		var aaa027=document.all.aaa027.value;
   		var data=Ext.getCmp('grid3').store.data;
   		for(var i=0;i<data.length;i++)
   		{
   			data.itemAt(i).set('aaa027',aaa027);
        	data.itemAt(i).set('check',true);
        	data.itemAt(i).set('flag','update');
   		}
   }
   
   
   

