 var handleStep = 0;
 //////////////////////报销主信息盘片导入//////////////////////////////
 function  excuteExcel1(){
 	var fpath = document.all.upfile1.value;
	var gridData=readExcel2(fpath,"31");
	var kl19Store=Ext.getCmp("kl19").store;
	var kl19Data=new Array();
	var date=new Date();
    if(gridData!=null){
  		for(var i=1;i<gridData.length;i++){
  			kl19Data[i-1]=new Ext.data.Record({}); 
            kl19Data[i-1].data.zyjsh    = gridData[i][0];// 住院结算号 
			kl19Data[i-1].data.jsxh     = gridData[i][1];// 结算序号 
			kl19Data[i-1].data.yybm     = gridData[i][2];// 医院编号 
			kl19Data[i-1].data.grbh     = gridData[i][3];// 个人编号 
			kl19Data[i-1].data.xm       = gridData[i][4];// 姓名     
			kl19Data[i-1].data.xb       = gridData[i][5];// 性别     
			kl19Data[i-1].data.xz       = gridData[i][6];// 大险种类别 
			kl19Data[i-1].data.dylb     = gridData[i][7];// 待遇类别 
			kl19Data[i-1].data.ryrq     = gridData[i][8];// 入院日期 
			kl19Data[i-1].data.cyrq     = gridData[i][9];// 出院日期 
			var myDate = new Date(gridData[i][10]);
			kl19Data[i-1].data.zzjsrq   = formatJsDate(myDate) + " " + myDate.toTimeString().replace("UTC+0800","");// 最终结算日期 
			kl19Data[i-1].data.ybnd     = gridData[i][11];// 医保年度 
			kl19Data[i-1].data.zyts     = gridData[i][12];// 住院天数 
			kl19Data[i-1].data.cyzdjbmc = gridData[i][13];// 出院诊断疾病名称 
			kl19Data[i-1].data.ksmc     = gridData[i][14];// 科室名称 
			kl19Data[i-1].data.cwh      = gridData[i][15];// 病区床位 
			kl19Data[i-1].data.zfy      = gridData[i][16];// 总费用   
			kl19Data[i-1].data.zlfy     = gridData[i][17];// 自理费用 
			kl19Data[i-1].data.zffy     = gridData[i][18];// 自费金额 
			kl19Data[i-1].data.zwzf     = gridData[i][19];// 转外自负 
			kl19Data[i-1].data.qfbz     = gridData[i][20];// 起付标准额 
			kl19Data[i-1].data.ybfy     = gridData[i][21];// 医保费用 
			kl19Data[i-1].data.hjzf     = gridData[i][22];// 合计自负 
			kl19Data[i-1].data.tcje     = gridData[i][23];// 统筹金额 
			kl19Data[i-1].data.deje     = gridData[i][24];// 大额金额 
			kl19Data[i-1].data.bzje     = gridData[i][25];// 补助金额 
			kl19Data[i-1].data.lmje     = gridData[i][26];// 劳模金额 
			kl19Data[i-1].data.zxje     = gridData[i][27];// 专项金额 
			kl19Data[i-1].data.hjbxje   = gridData[i][28];// 合计报销金额 
			kl19Data[i-1].data.grxjzf   = gridData[i][29];// 个人现金支付 
			kl19Data[i-1].data.zyjsxbh  = gridData[i][30];// 转院介绍信编号	
  		}  		
  		kl19Store.removeAll();
  		kl19Store.add(kl19Data); 
  		handleStep = handleStep+1;
    }
 }
 //////////////////////明细信息盘片导入//////////////////////////////
 function excuteExcel2(){
 	var fpath = document.all.upfile2.value;
 	var gridData=readExcel2(fpath,"19");
	var kl22Store=Ext.getCmp("kl22").store;
	var kl22Data=new Array();
	var date=new Date();
    if(gridData!=null){
  		for(var i=1;i<gridData.length;i++){
  			kl22Data[i-1]=new Ext.data.Record({}); 
            kl22Data[i-1].data.zyjsh  = gridData[i][0];// 住院结算号          
			kl22Data[i-1].data.jsxh   = gridData[i][1];// 结算序号 
			kl22Data[i-1].data.yzxh   = gridData[i][2];// 医嘱序号
			kl22Data[i-1].data.ybmlid = gridData[i][3];// 医保目录ID 
			kl22Data[i-1].data.ybmlmc = gridData[i][4];// 医保目录名称 
			kl22Data[i-1].data.mllb   = gridData[i][5];// 目录类别 
			kl22Data[i-1].data.fpgl   = gridData[i][6];// 发票类别 
			kl22Data[i-1].data.zffl   = gridData[i][7];// 自负分类 
			kl22Data[i-1].data.jx     = ((gridData[i][8] != null)?(gridData[i][8]):("其他"));// 剂型     
			kl22Data[i-1].data.gg     = ((gridData[i][9] != null)?(gridData[i][9]):("其他"));// 规格     
			kl22Data[i-1].data.dw     = ((gridData[i][10] != null)?(gridData[i][10]):("其他"));// 单位     
			kl22Data[i-1].data.dj     = gridData[i][11];// 标准价格 
			kl22Data[i-1].data.ts     = ((gridData[i][12] != null)?(gridData[i][12]):0);// 帖数     
			kl22Data[i-1].data.sl     = gridData[i][13];// 数量     
			kl22Data[i-1].data.je     = gridData[i][14];// 金额     
			kl22Data[i-1].data.zfbl   = gridData[i][15];// 自付比例 
			kl22Data[i-1].data.zfje   = gridData[i][16];// 自付金额 
			kl22Data[i-1].data.rq     = gridData[i][17];// 日期     
			kl22Data[i-1].data.bz     = ((gridData[i][18] != null)?(gridData[i][18]):("暂无"));// 备注  
  		}  		
  		kl22Store.removeAll();
  		kl22Store.add(kl22Data); 
  		handleStep = handleStep+1;
    }
 }
  //////////////////////EXCEL导入//////////////////////////////
  function doInsert(){
  	if(handleStep == 0 ){
  		alert("先将数据导入Grid表格中!");
  	}else if(handleStep == 1){
  		alert("请确认报销主信息和报销明细都导入Grid表格中!");
  	}else if(handleStep == 2){
  		odin.ext.getCmp('kl19').stopEditing();
	 	odin.ext.getCmp('kl22').stopEditing();
	 	odin.getGridJsonData("kl19");
	 	odin.getGridJsonData("kl22");
	 	odin.msg="批量增加中.....";
	 	document.all.handleStep.value = handleStep;
	 	odin.submit(document.BatchReimburseForm,doInsertSuccess,null);	
  	}
	if(handleStep >= 3){
  		alert("操作有误!不要重复导入数据库!");
  		handleStep = 3;
  	}
  }
  function doInsertSuccess(){
  	alert("导入数据库成功！");
  	handleStep = handleStep + 1;
  	var kl19Store = Ext.getCmp("kl19").store;
//  	Ext.getCmp("kl22").store.removeAll(); 	
//  	Ext.getCmp("kl19").store.removeAll();
//  	for(var i=0;i<kl10Store.length;i++){
//  		
//  	}

  }
  //////////////////////批量计算并保存//////////////////////////////
  function doCalcAndSave(){
  	if(handleStep == 3)	{
  		document.all.handleStep.value = handleStep;
  		odin.submit(document.BatchReimburseForm,doCalcAndSaveSuccess,null);	
  	}else{
  		alert("操作有误!");
  	}	
  }
  
  function doCalcAndSaveSuccess(){
  	alert("计算保存成功!");
  	
  }
   //////////////////////批量保存//////////////////////////////
  function doSave(){
  	
  }
  
  function doDeleteall(){
  	document.all.handleStep.value = "0";
  	odin.msg="清空临时表数据.....";
  	odin.submit(document.BatchReimburseForm,null,null);	
  	odin.reset();
  }
  

