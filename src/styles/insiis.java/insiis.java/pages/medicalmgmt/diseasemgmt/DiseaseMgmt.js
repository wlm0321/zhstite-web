
	var fileNameSim = "疾病明细导出";
	var sheetNameSim ="疾病明细导出";
	var querySQLSim = "";
	    
	function doTab(obj){
		if(window.event.keyCode == "0x09"){
			doTime(obj);
		}
	}
	function doTime(obj){
		var thisTime = obj.value.replace(/-/g,"");
		if(thisTime==""){
			obj.value="";
		}else{
			obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
		}	
	}
	function doAae031(obj){
		if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "")=="--"||document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "")<1){
			alert("请选择开始时间");
			return;       
		}
		var thisTime = obj.value.replace(/-/g,"");
	 
		if(thisTime<document.all.aae030.value.replace(/-/g,"")){
			alert("开始时间不能大于结束时间！");
			return;
			obj.value="";
		}
	}
	function getAka035(){
		var oiDTO = {};
  		getAka035KeyAndValue(oiDTO,getAka035KeyAndValueSuccess,null); 
	}
    
    function getCode1(){
  		document.all.aka035.value=document.all.eke070.value;
	}
	
	function query2(){
		odin.ext.getCmp('grid1').store.removeAll();
		var saka121 = document.all.saka121.value;//疾病名称
		var saka020 = document.all.saka020.value;//拼音简码
		var saka021 = document.all.saka021.value;
		var saae100 = document.all.saae100.value;
		var saae013 = document.all.saae013.value;
		var aae030_1 = document.all.aae030_1.value;
		aae030_1 = aae030_1.replace(/\s|\-/g, "");//去掉所有空格及"-"
		
	    var sql ="";
	    if(aae030_1.length>0){
			sql += " and a.aae030<="+aae030_1+" and nvl(a.aae031,20991231)>="+aae030_1;
		}
		if(saka121 != '' && saka121 != null){
			sql += " and a.aka121 like '%" + saka121 +"%'";
		} 
		if(saka020 != '' && saka020 != null){
			sql += " and a.aka020 like '%" + saka020.toUpperCase() +"%'";
		}
		if(saka021 != '' && saka021 != null){
		    sql += " and a.aka021 like '%" + saka021.toUpperCase() +"%'";
		} 
		if(saae100 != '' && saae100 != null){
		    sql += " and a.aae100 = '" + saae100 +"'";
		}   
		if(saae013 != '' && saae013 != null){
		    sql += " and a.aae013 = '" + saae013 +"'";
		}   
		var sql1=" select aaz164,aka120,aka121,aka062,aka122,aka035,aae030,aae031,aka020,aka021,aae100,aae013 from ka06 a where 1=1 " ;
		querySQLSim = "select aka120 疾病编码,aka121 疾病名称,aka020 拼音简码,aka021 五笔简码,aae030 生效时间,aae031 失效时间," +
				"sbp_public.f_Get_Codeview('AAE100', aae100) 有效标志,aae013 备注 from ka06 a where 1=1"+sql;
		var params = {};
	        params.querySQL = sql1+sql;
	        params.sqlType = "SQL";
	    odin.loadPageGridWithQueryParams('grid1', params);
	}
	
	function query2Success(response){
		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.aka120=response.data[i].aka120;
  			grid1Data[i].data.aka121=response.data[i].aka121;
  			grid1Data[i].data.aka062=response.data[i].aka062; 	//英文名称		
  			grid1Data[i].data.aka122=response.data[i].aka122;//病种分类
  			grid1Data[i].data.aae030=response.data[i].aae030;
  			grid1Data[i].data.aae031=response.data[i].aae031; 			
  			grid1Data[i].data.aka020=response.data[i].aka020; 			
  			grid1Data[i].data.aka021=response.data[i].aka021;
  			grid1Data[i].data.aae100=response.data[i].aae100; 			
  			grid1Data[i].data.aae013=response.data[i].aae013;
  			grid1Data[i].data.aaz164=response.data[i].aaz164; 			
  			grid1Data[i].data.aka035=response.data[i].aka035;
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
	}
	
	
	
	function expPersonInfo(){
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
	}
	
	function doDbClick(grid,rowIndex,event){
		 
		var grid=Ext.getCmp('grid1');
		var ds=grid.store.data;
		 
		document.all.aka120.value=ds.itemAt(rowIndex).get("aka120");
		document.all.aka121.value=ds.itemAt(rowIndex).get("aka121");
		 
		var date1 = ds.itemAt(rowIndex).get("aae030");
		var yy = date1.toString().substr(0,4);
		var mm= date1.toString().substr(4,2);
		var dd= date1.toString().substr(6);
		var sysdate=yy+"-"+mm+"-"+dd;
		document.all.aae030.value=sysdate;	
		 
		if(ds.itemAt(rowIndex).get("aae031")==null){
			document.all.aae031.value="";
		}else{
			var date2 = ds.itemAt(rowIndex).get("aae031");
			var yy = date2.toString().substr(0,4);
			var mm= date2.toString().substr(4,2);
			var dd= date2.toString().substr(6);
			var sysdate1=yy+"-"+mm+"-"+dd;
			document.all.aae031.value=sysdate1;
		}
		document.all.aka020.value=ds.itemAt(rowIndex).get("aka020");
		document.all.aka021.value=ds.itemAt(rowIndex).get("aka021");
		odin.setSelectValue("aae100",ds.itemAt(rowIndex).get("aae100"));
		odin.setSelectValue("aae013",ds.itemAt(rowIndex).get("aae013"));
		document.all.aaz164.value=ds.itemAt(rowIndex).get("aaz164");
	}
	
	function findEspecialInfoSuccess(response){
		odin.setSelectValue('eke070',response.data.eke070);
	}
	
	function save1(cxobj){
		if(MDParam.param1=='1'){
	 		cxobj.disable();
			return;
	 	}
	  	if(document.all.aka121.value==""){
	  	       alert("病种名称不能为空");
	  	       return false;   
	  	}
	  	if(document.all.aae100.value==""){
	  	       alert("有效标志不能为空");
	  	       return false;   
	  	}
	  	if(document.all.aaz164.value == "" || document.all.aaz164.value == null){
			if(document.all.biaoji.value != 1 ){
				alert("要新增项目请先点击新增按钮");
				odin.reset(); 
				return;
			}
		}
		odin.submit(document.DiseaseMgmtForm,doSuccess,null); 				
	}
	
	function doSuccess(){
  		alert("操作完成");
  		document.all.biaoji.value="";
  		query2();
  	}
  	
  	function save2(cxobj){
  		if(MDParam.param1=='1'){
	 		cxobj.disable();
	 		return;
		}
  		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
		document.all.aae030.value=sysdate;	
		document.all.aka120.value="";
		document.all.aka121.value="";
		document.all.aae031.value="";
		document.all.aka020.value="";
		document.all.aka021.value="";
		odin.setSelectValue("aae100","1");
		odin.setSelectValue("aae013","");
		document.all.aaz164.value="";
		document.all.biaoji.value="1";
	}
	
	function getIme1(){	
    	var ekz021;
    	ekz021=document.all.aka121.value;
    	if(ekz021.replace(/(^\s*)|(\s*$)/g, "").length>0){
			getIme(ekz021.replace(/(^\s*)|(\s*$)/g, ""),getImeSuccess,null);
		}
    }
    
    function getImeSuccess(response){
        document.all.aka020.value=response.data.aka020;
        document.all.aka021.value=response.data.aka021;		
	}
	
	function check()
    {	
		if(document.all.aka121.value=="")
	   	{
	      alert("请先输入病种名称");
	      odin.setSelectValue("aka122","");
	      return false;   
	    }	
    }
	function valid_Aka120(){
		var dd=document.all.aka120.value.indexOf('/',1);
    	var cc=document.all.aka120.value.indexOf('.',1);
    	if((dd==-1)&&(cc==-1)){
    		alert("不符合ICD10编码规则");
    	 	document.all.aka120.value="";
    	}
    	if(dd==-1){
    		document.all.aka122.value=document.all.aka120.value.substring(0,cc);
    	}else{
    		document.all.aka122.value=document.all.aka120.value.substring(0,dd);
    	}
		var medDTO ={};
			medDTO.aka120=document.all.aka120.value;
		    medDTO.aaz164=document.all.aaz164.value;
		validAka020(medDTO,succ,null);//写错了 是aka120
	}
	function succ(response){
		if(response.data=='-1'){
			alert("该编码已经存在，请更换");
			document.all.aka120.value="";
			return;
		}
	}
	
	
	
	

