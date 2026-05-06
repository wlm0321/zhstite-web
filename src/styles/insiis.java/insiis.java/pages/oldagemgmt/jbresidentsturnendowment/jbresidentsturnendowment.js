	 
	var canSave = false;  
	var candocalculate = false;  
	 
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		
		var aac001 = document.all.aac001.value;
		//basicVerify(aac001,basicVerifySucc,basicVerifyFail);		
		getPersonInfo(aac001,getPersonInfoSucc,null);
		checkgetPersonInfo(aac001,checkgetPersonInfosucc,null);
		ArePaymentInformation(aac001,ArePaymentInformationSuccess,null);
		cheakState(aac001,cheakstateSucc,null);
		document.all.eac001.value = record.eac001;
	}
	function cheakstateSucc(response){
		if(response.data!="正常"){
			alert(response.data);
		}
	}
	function ArePaymentInformationSuccess(response){
		if(response.data=="1"){
			alert("2014年７月１日后已有缴费信息!");
		}
	}
	function checkgetPersonInfosucc(response){
		var flag=0;
//		if( response.data==null){
//		alert("该人员未参加职保和居保");
//		odin.reset();
//	}
	for(var i = 0; i < response.data.length; i++){
		if(response.data[i].aae140=="10"){
			flag=flag+1;
		}
		if(response.data[i].aae140=="12"){
			flag=flag+2;
		}
	}
	
//	if(flag==1){
//		alert("该人员未参加居保");
//		//odin.reset();
//	}
	if(flag==2){
		alert("该人员未参加职保");
		//odin.reset();
	}
	
	}
	function getPersonInfoSucc(response){
		var gridStore = Ext.getCmp("grid").store;
			var gridData = new Array();
		for(var i = 0; i < response.data.length; i++){
			gridData[0] = new Ext.data.Record({});
		gridData[0].data.aac009 = response.data[0].aac009;
		if(response.data[0].aic020=="0"){
			gridData[0].data.aic020 ="-----";
		}else{
			gridData[0].data.aic020 = response.data[0].aic020;
		}
		gridData[0].data.aaz289 = response.data[0].aaz289;
		
		}
		gridStore.removeAll();
  	gridStore.add(gridData);
	}
	/**
	 * 加载工伤待遇基本信息失败时调用的方法。
	 */
	function basicVerifyFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	/**
	 * 加载工伤待遇基本信息成功时调用的方法。
	 */
	function basicVerifySucc(response){
		
		//终止年月
		document.all.eac061.value = SysParam.pjym;
		
		//支付方式默认为:银行委托发放
		odin.setSelectValue("aae145","11");
		aae145Change();
		
		//与参保人关系默认为:本人
		odin.setSelectValue("eae021","01");
		eae021Change();
		
	}
	
	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
	function save(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
		if(!canSave){
			alert("请先点击[计算]按钮计算待遇！");
			return;
		}
		
		
		odin.getGridJsonData("grid1");
		odin.submit(jbreform,doSuccess,null);
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(response){
  		alert("操作成功！");
  		print(response.data);
  		
  		odin.reset();
  	}
    
    function print(aaz002){
    	//alert(aaz002);
    	var gridStore = Ext.getCmp("grid1").store;
    	var jj="";
    	
    	var aae013=document.all.aae013.value;
    	for(var i=0;i<gridStore.data.length;i++){
    		jj=jj+gridStore.data.itemAt(i).get("zsnx")+",";
    	}
    	
		if(confirm("是否打印？")){
			odin.billPrint("JX01010116","","aaz002 "+aaz002+" jfny "+jj+" aae005 "+ document.all.aae005.value+" aae013 "+aae013,true);
		
			
		}
    }
    
    function doReset(){
    	odin.reset();
    }
       function add(){
    		odin.addGridRowData('grid1',{zsnx:''});
    		canSave = false;
    }
       function del(){
    var store = Ext.getCmp('grid1').store;
	var grid1Data=new Array();
	var i=0;
	while(i<store.data.length-1){ 
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.zsnx=store.data.itemAt(i).get('zsnx');
		i++;
	}

 		store.removeAll();
 		store.add(grid1Data);
 		canSave = false;
    }
    /**
	 * 当暂停年月改变时调用
	 */
    function eac061Change(){
    	var eac061 = document.all.eac061.value;
    	if(eac061.length != 6){
    		alert("请输入正确格式的时间！例如：200805");
    		document.all.eac061.value = "";
    		return;
    	}
    	canSave = false;
    }
    
    
    function doCount(){
    	var aac001 = document.all.aac001.value;
    	document.all.biaoji.value=document.all.biaoji_s.checked;
    	
    	if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
    	var eac060 = document.all.eac060.value;
    	if(eac060 == null || eac060 == ""){
    		alert("必须先选定折算原因！");
    		return;
    	}
    	var eac061 = document.all.eac061.value;
    	if(eac061 == null || eac061 == ""){
    		alert("必须先输入折算年月！");
    		return;
    	}
    	calculateBenefit(aac001,eac061,calculateBenefitSucc,calculateBenefitFail);
    		
    }
    
    function calculateBenefitSucc(response){

    		document.all.eic007.value=response.data.eac046;
    		var eic007=document.all.eic007.value;
	var jishu=response.data.eic005sss;//自谋职业缴费基数
//var nianbutie=parseFloat(response.data.eac058)/parseFloat("12");
//if(nianbutie<6){
//	document.all.qtzf.value=nianbutie;
//}else if(nianbutie>=6&&nianbutie<=10){
//	document.all.qtzf.value=(parseFloat(nianbutie)-parseFloat("5"))*2+parseFloat("5");
//}else if(nianbutie>=11&&nianbutie<=15){
//	document.all.qtzf.value=(parseFloat("15")+(parseFloat(nianbutie)-parseFloat("10"))*3);
//}
	document.all.qtzf.value=response.data.eac027l;
	    	document.all.eac048.value=parseFloat(response.data.eic008);
    	
    	document.all.eac046.value=parseFloat(response.data.eic008)+parseFloat(eic007)+parseFloat(document.all.qtzf.value);
    	
    	document.all.qtzf1.value=Math.floor((parseFloat(document.all.eac046.value))/parseFloat(jishu))*parseFloat(jishu);
    	document.all.qtzf4.value=Math.floor((parseFloat(document.all.eac046.value))/parseFloat(jishu));
    	document.all.qtzf3.value=jishu;
    	document.all.qtzf2.value=(parseFloat(document.all.eac046.value)-parseFloat(document.all.qtzf1.value)).toFixed(2);
    	
    	var eic007t = response.data.eic007t;
    	var eic008t = response.data.eic008t;
    	var eac027lt = response.data.eac027lt;
    	document.all.eic007t.value = parseFloat(eic007t).toFixed(2);
    	document.all.eic008t.value = parseFloat(eic008t).toFixed(2);
    	document.all.eac027lt.value = parseFloat(eac027lt).toFixed(2);
    	document.all.qtzf31.value = Math.floor((parseFloat(document.all.eic007t.value)+parseFloat(document.all.eic008t.value)+parseFloat(document.all.eac027lt.value))*100)/100;
     	
    	
    	calculateyear(document.all.aac001.value,document.all.qtzf4.value,document.all.biaoji.value,calculateyearsucc,null);
		canSave = true; 
		candocalculate =true;
    }
    
  function  docalculate(){
  	if(!candocalculate){
			alert("请先点击[计算]按钮计算待遇！");
			return;
		}
  			var gridStore = Ext.getCmp("grid1").store;
  			document.all.qtzf1.value=parseFloat(document.all.qtzf3.value)*gridStore.data.length;
  			alert((parseFloat(document.all.eac046.value)-parseFloat(document.all.qtzf1.value)).toFixed(2))
     	document.all.qtzf2.value=(parseFloat(document.all.eac046.value)-parseFloat(document.all.qtzf1.value)).toFixed(2);
     	document.all.qtzf4.value=gridStore.data.length;
		canSave = true;  
		docount111();
  }
    function docount111(){
    	var personbl=0;
    	var czbl=0;
    	var nxbl=0;
    	personbl=parseFloat(document.all.eic007.value)/parseFloat(document.all.eac046.value);
    	czbl=parseFloat(document.all.eac048.value)/parseFloat(document.all.eac046.value);
    	nxbl=parseFloat(document.all.qtzf.value)/parseFloat(document.all.eac046.value);
    	document.all.qtzf11.value=(parseFloat(document.all.qtzf1.value)*personbl).toFixed(2);
    	document.all.qtzf12.value=(parseFloat(document.all.qtzf1.value)*czbl).toFixed(2);
    	document.all.qtzf13.value=(parseFloat(document.all.qtzf1.value)*nxbl).toFixed(2);
    	document.all.qtzf21.value=(parseFloat(document.all.qtzf2.value)*personbl).toFixed(2);
    	document.all.qtzf22.value=(parseFloat(document.all.qtzf2.value)*czbl).toFixed(2);
    	document.all.qtzf23.value=(parseFloat(document.all.qtzf2.value)*nxbl).toFixed(2);
    }
    
     function calculateyearsucc(response){
     	if( response.data.length==0){
     		alert("该人员职保没有可以折算的年限！");
     		odin.reset();
     	}
     	document.all.qtzf1.value=parseFloat(document.all.qtzf3.value)*response.data.length;
     	document.all.qtzf2.value=(parseFloat(document.all.eac046.value)-parseFloat(document.all.qtzf1.value)).toFixed(2);
     	document.all.qtzf4.value=response.data.length;
     	var gridStore = Ext.getCmp("grid1").store;
			var gridData = new Array();
		for(var i = 0; i < response.data.length; i++){
			gridData[i] = new Ext.data.Record({});
		gridData[i].data.zsnx = response.data[i].year;}
		
		gridStore.removeAll();
  	gridStore.add(gridData);
  	docount111();
     }
    function calculateBenefitFail(response){
    	odin.showErrorMessage(response);
    }
    
    function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "1"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "0"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display="";
		}
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display=""; 
		}
		if(aae145 == "3"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "4"){	//信汇
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display=""; 
		}
	}
	
    function clearAll(){
		document.all.eac014.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";
		document.all.aae133.value = "";
		document.all.aae136.value = "";
		document.all.aae010.value = "";
		document.all.aae009.value = "";
		document.all.eaz049.value = "";
		odin.setSelectValue("aae008",""); 
		odin.setSelectValue("eae021",""); 
	}
	
	function eae021Change(){
		var eae021 = document.all.eae021.value;
		if(eae021 == "01"){
			document.all.aae133.value = document.all.aac003.value;
			document.all.aae136.value = document.all.aae135.value;
			aae136change();
		}else{
			document.all.aae133.value = "";
			document.all.aae136.value = "";
		}
	}
	/**
	 * 根据领取人证件号获取银行账号信息
	 */
	function aae136change()
	{
		var aae136=document.all.aae136.value;
		getReciAcc(aae136,getReciAccSucc,null);
	}
	
	function getReciAccSucc(response)
	{
		//alert(response.data.aae009)
		odin.setSelectValue('aae008',response.data.aae008);
		document.all.aae010.value=response.data.aae010;
		document.all.aae009.value=response.data.aae009;
		document.all.eaz049.value=response.data.eaz049;
		
	}
	function aftereditor(e){
		var grid = e.grid;
	    var value = e.value;
	    var row = e.row;
	    var column = e.column;
	    var rowData=grid.store.getAt(row);
	    if(column == 13){
		   	odin.afterEditForEditGrid(e);
		   	var aaz289=rowData.get("aaz289");
		    getAaz289(aaz289,getAaz289Succ,null);
		     function getAaz289Succ(response){
		     	if(response.data!=null){
		     		rowData.set("aae180_upper",response.data.aae180_upper);
		     		rowData.set("aae180_lower",response.data.aae180_lower);
		     		rowData.set("aic020",response.data.aae180_upper);	
		     	}else{
		     		rowData.set("aae180_upper",0);
		     		rowData.set("aae180_lower",0);
		     		rowData.set("aic020","-----");	
		     	}
		    }
	    }
	    
	    if(column==15){
	    	var aae035=rowData.get("aae035");
	    	var data=SysParam.sysdate;
			var aae035_1=data.format('Ymd');
			if(aae035>aae035_1){
				alert("到账时间不能大于当前业务时间");
				rowData.set("aae035",aae035_1);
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
        if(column==13){
        	findAaz289(findSucc,null);
        	function findSucc(response){
	        	var str = "aaa102 in("+response.data+")";
	        	odin.loadDataForSelectStore('aaz289_filter','AAZ289',null,str);
        	}
        }	
	}
	
	function aae145Change(response){
		var aae145 = document.all.aae145.value;
		
		if(aae145 == "21"){	//社保直接发放
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display=""; 
			
			//getBankAccountInfo(aaz001,getInfoSucc,null); 
		}
		if(aae145 == "11"){	//银行委托发放
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "12"){	//委托邮寄发放
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		
	}
    


