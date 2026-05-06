
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		var aac001 = document.all.aac001.value;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);		
	}
	
	/**
	 * 加载工伤人员档案失败时调用的方法。
	 */
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	/**
	 * 加载工伤人员档案成功时调用的方法。
	 */
	function loadBasicMessageSucc(response){
		//工伤发生时间
		document.all.alc020.value=response.data.alc020;	
		//单位ID
		document.all.aaz001.value=response.data.aaz001;
		document.all.eab001.value=response.data.eab001;
		document.all.aae044.value=response.data.aae044;
		//人员参保关系ID
		document.all.aaz159.value=response.data.aaz159;
		//伤残等级
		odin.setSelectValue("ala040",response.data.ala040);
		//护理依赖等级
		odin.setSelectValue("alc060",response.data.alc060);
		//支付方式
		odin.setSelectValue("aae145",response.data.aae145);
		//银行行号
		odin.setSelectValue("aae008",response.data.aae008);
		//银行帐号
		document.all.aae010.value=response.data.aae010;
		//银行账户名称
		document.all.aae009.value=response.data.aae009;
		//开户银行名称
		document.all.eaz049.value=response.data.eaz049;
		//收款人姓名
		document.all.eac014.value=response.data.eac014;
		//收款人地址
		document.all.eac015.value=response.data.eac015;
		//收款人邮编
		document.all.eac016.value=response.data.eac016;
		//一次性待遇总和
		document.all.elc014.value=response.data.elc014;
		//已领取总额
		document.all.elc015.value=response.data.elc015;
		//本次实发金额
		document.all.elc016.value=response.data.elc016;	
		//备注
		document.all.aae013.value=response.data.aae013;
		
		aae145Change();
		
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.items.length);
  		for(i=0;i<response.data.items.length;i++){
    		rs[i] = new Ext.data.Record(response.data.items[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);	
  		//获取市平工资
  		selectLocalavg(document.all.alc020.value,selectLocalavgSucc,selectLocalavgFail);

	}		
	function selectLocalavgSucc(response){
		document.all.elc001s.value=response.data.eac001s;
	}
	function selectLocalavgFail(response){
		odin.showErrorMessage(response);
	}
	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
	function save(){
		var aac001 = document.all.aac001.value;
		var aae145 = document.all.aae145.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
		if(aae145 == "11"){
			var aae008 = document.all.aae008.value;	
			if(aae008 == null || aae008 == ""){
    			alert("银行行号不能为空！");
    			return;
    		}	
		}
		if(aae145 == "12"){
			var eac014 = document.all.eac014.value;		
			var eac015 = document.all.eac015.value;	
			var eac016 = document.all.eac016.value;	
			if(eac014 == null || eac014 == "" || eac015 == null || eac015 == "" || eac016 == null || eac016 == ""){
				alert("收款人姓名、地址、邮编不能为空！");
    			return;
			}
		}
		odin.submit(fixToOncePayForm,doSuccess,doFail);
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(response){
  		alert("保存成功！");
  		odin.reset(); 		
  		var aaz002 = response.data;
		var aae145 = document.all.aae145.value;
		var aae010 = document.all.aae010.value;
		var aae009 = document.all.aae009.value;
		var eaz049 = document.all.eaz049.value;
/*		
		if(aae145 == "0"){	//社保直接发放
			if(aae010==null || aae010=="" || aae009==null || aae009=="" || eaz049==null || eaz049==""){
				if(confirm("是否打印社保基金一次性支付单？")){
  					odin.billPrint("YW02010004","","YWRZID "+aaz002,true);
  				}
			}else{
  				if(confirm("是否打印工伤一次性支付单？")){
  					odin.billPrint("YW02010003","","YWRZID "+aaz002,true);
  				}
			}	
		}
*/
//		 if(aae145 == "21"){	//社保直接发放
//  			if(confirm("是否打印工伤一次性支付单？")){
//  				odin.billPrint("YW02010003","","YWRZID "+aaz002,true);
//  			}	
//		}
  	}
  	
  	/**
	 * 保存失败之后的回调函数
	 */
	function doFail(response){
  		odin.showErrorMessage(response);
  	}
    
    function doReset(){
    	odin.reset();
    }
    
    function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "31"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "21"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display=""; 
			var aaz001 = document.all.aaz001.value;
			if(aaz001 == null || aaz001 == ""){
    			return;
    		}
			getBankAccountInfo(aaz001,getInfoSucc,null); 
		}
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "12"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		
	}
	
	function getInfoSucc(response){
		document.all.aae010.value = response.data.aae010;
		document.all.aae009.value = response.data.aae009;
		document.all.eaz049.value = response.data.eaz049;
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
		}else{
			document.all.aae133.value = "";
			document.all.aae136.value = "";
		}
	}
	
	function eae055Change(){
		
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('eae056','EAE056',null,filter);
		odin.setSelectValue("eae056","");
	}
    function elc015Change(){
    	var elc015 = document.all.elc015.value;
    	var elc014 = document.all.elc014.value;
    	document.all.elc016.value =elc014-elc015;
    }	  

