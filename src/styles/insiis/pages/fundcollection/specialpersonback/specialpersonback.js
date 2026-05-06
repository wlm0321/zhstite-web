	var documpute = false;
	var birth=0;
	var today=0;
	var aac001;
	//清空操作
	function reset(){
		odin.reset();
	}
	function query(){
		search();
	}
	function clear(){
		reset();
	}
	function compute(){
		Calculate();
		documpute = true;
	}
	function save(){
		if(documpute != true){
			alert("请先计算后,再保存!");
			return false;
		}
		Save();
	}
	
	//查询个人参保信息
	function search(){
		var aac001 = document.all.aac001.value;
		var aaz001 = document.all.aaz001.value;
		getPersonnelEndowmentInfo(aac001,aaz001,searchSuccess,null);
		checkEaz133(aaz001,getEab014Success,null);
	}
	
	//获取该人员的汇总方式
	function getEab014Success(response){
		if(response.data='0'){
			odin.setSelectValue('eaz133',"1");
		}else{
			odin.setSelectValue('eaz133',"2");
		}
		odin.setSelectValue('eaz133',"2");
	}
	
	//获取个人信息
	function findPersonInfo(response){
    	 aac001 = response.aac001;
    	 document.all.aac001.value=aac001;
    	 document.all.aac003.value = response.aac003;
    	var aac006= response.aac006;
    	// birth=parseFloat(aac006.toString().substring(0,4))*12*30+parseFloat(aac006.toString().substring(4,6))*30+parseFloat(aac006.toString().substring(6,8));
  		   birth=parseFloat(aac006.toString().substring(0,6));
  		 //today=parseFloat(2011*12*30+12*30+31+1);
  		var aae002 = document.all.aae002.value;
  		/*
  		if(aae002-birth-6000<=0){
  			document.all.aaa116.value=0;
  		}else{
  			odin.confirm("该人员到了退休年龄60，是否打折?",check10);
  		}
  		**/
  		
  		////2020开始不打折
  		document.all.aaa116.value=0;
		var aaz001 = document.all.aaz001.value;
    	if(aac001 != ""){
    		var grid1Store = Ext.getCmp("ac20").store;
    		grid1Store.removeAll();
    		var grid2Store = odin.ext.getCmp("ac45").store;
    		grid2Store.removeAll();
    		odin.ext.getCmp('mygroupBox1').hide();
    	    document.all.aac001.value = aac001;
    	  
    	    if(aaz001!=""){
    	    	getPersonnelEndowmentInfo(aac001,aaz001,searchSuccess,null);
    	    	getPersonnelShuXing(aac001,checkPersonInfoSuccess,null);	
    	    }
    	}
  		
  		
	}
	
	function check10(btn){
	    
		if(btn!="ok"){
			document.all.aaa116.value=0;
			var aaz001 = document.all.aaz001.value;
	    	if(aac001 != ""){
	    		var grid1Store = Ext.getCmp("ac20").store;
	    		grid1Store.removeAll();
	    		var grid2Store = odin.ext.getCmp("ac45").store;
	    		grid2Store.removeAll();
	    		odin.ext.getCmp('mygroupBox1').hide();
	    	    document.all.aac001.value = aac001;
	    	  
	    	    if(aaz001!=""){
	    	    	getPersonnelEndowmentInfo(aac001,aaz001,searchSuccess,null);
	    	    	 getPersonnelShuXing(aac001,checkPersonInfoSuccess,null);	
	    	    }
	    	}
		}else{
			
		   //var	year=parseInt((today-birth-60*12*30)/360);
  		   //var  yue	=(today-birth-60*12*30)%360;
  		   var aae002 = document.all.aae002.value;
  		     var yue=aae002-birth-6000;
	  		  if(yue>1000){
	  		   	yue=1000;
	  		   }
	  		   //alert(Math.ceil(yue/100));
	  		yue=Math.ceil(yue/100);
	  		//alert(yue);
	  		   
  		   document.all.aaa116.value=1-yue*0.05;
  		   
  		   var aaz001 = document.all.aaz001.value;
	    	if(aac001 != ""){
	    		var grid1Store = Ext.getCmp("ac20").store;
	    		grid1Store.removeAll();
	    		var grid2Store = odin.ext.getCmp("ac45").store;
	    		grid2Store.removeAll();
	    		odin.ext.getCmp('mygroupBox1').hide();
	    	    document.all.aac001.value = aac001;
	    	  
	    	    if(aaz001!=""){
	    	    	getPersonnelEndowmentInfo(aac001,aaz001,searchSuccess,null);
	    	    	 getPersonnelShuXing(aac001,checkPersonInfoSuccess,null);	
	    	    }
	    	}
		}
	 }	
	
	

	
	
	
	   function checkPersonInfoSuccess(response){
	   	  if(response.data.eac303==null||response.data.eac303==""){
	   	  	  				odin.setSelectValue('eac303','0');
	   	  }else{
	   	  	  			odin.setSelectValue('eac303',response.data.eac303);
	   	  }
	   	    if(response.data.eac303==null||response.data.eac303==""){
	   	  	  			odin.setSelectValue('eac303','0');
	   	  }else{
	   	  	  				 		odin.setSelectValue('eac302',response.data.eac302);
	   	  }
	    if(response.data.eac303==null||response.data.eac303==""){
	   	  	  				odin.setSelectValue('eac300','0');
	   	  }else{
	   	  	  				 	odin.setSelectValue('eac300',response.data.eac300);
	   	  }
	 	    if(response.data.eac303==null||response.data.eac303==""){
	   	  	  			 		odin.setSelectValue('eac301','0');	
	   	  }else{
	   	  	  			 		odin.setSelectValue('eac301',response.data.eac301);	
	   	  }
	   	  

	 
   }
	
	
	function getUnits(){
		var aac001 = document.all.aac001.value;
		var aaz001 = document.all.aaz001.value;
		var aab001 = document.all.aab001.value;
	
		if(aab001=="997224"){
			odin.setSelectValue('eac300','1');
			odin.setSelectValue('eac301','0');
			odin.setSelectValue('eac302','0');
			odin.setSelectValue('eac303','0');
		}else if(aab001=="997225"){
			odin.setSelectValue('eac301','1');
			odin.setSelectValue('eac300','0');
			odin.setSelectValue('eac302','0');
			odin.setSelectValue('eac303','0');
		}else if(aab001=="997226"){
			odin.setSelectValue('eac302','1');
			odin.setSelectValue('eac301','0');
			odin.setSelectValue('eac300','0');
			odin.setSelectValue('eac303','0');
		}else if(aab001=="997227"){
			odin.setSelectValue('eac303','1');
			odin.setSelectValue('eac301','0');
			odin.setSelectValue('eac302','0');
			odin.setSelectValue('eac300','0');
		}
		
		
		if(aac001==null||aac001==''){
			alert('请输入人员！')
			return false;
		}
		getPersonnelEndowmentInfo(aac001,aaz001,searchSuccess,null);
		//getEab014(aaz001,getEab014Success,null);
	}
	
	//查询成功
	function searchSuccess(response){
		var grid1Store = odin.ext.getCmp("ac20").store;
		var grid1Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			grid1Data[i] = new odin.ext.data.Record({});
			grid1Data[i].data.check = false;
			grid1Data[i].data.aaz157 = response.data[i].aaz157;
			grid1Data[i].data.aaz159 = response.data[i].aaz159;
			grid1Data[i].data.aac003 = document.all.aac003.value;
			grid1Data[i].data.aae140 = response.data[i].aae140;
			grid1Data[i].data.aab033 = response.data[i].aab033;
			grid1Data[i].data.ezd001 = response.data[i].ezd001;
			grid1Data[i].data.aaz001 = response.data[i].aaz001;
			grid1Data[i].data.aac001 = response.data[i].aac001;
			grid1Data[i].data.aic020 = response.data[i].aic020;
			grid1Data[i].data.eaa048 = response.data[i].aic020;
			grid1Data[i].data.aaz289 = response.data[i].aaz289;
			grid1Data[i].data.eaz036 = document.all.eaz036.value;
			grid1Data[i].data.eaz037 = document.all.eaz037.value;
		}
		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
	}
	
	//设置征收方式
	function setAab033(){
		var aab033 = document.all.aab033.value;
		if(aab033 == null){
			aab033 = "";
		}
		if(aab033=='2'||aab033=='6'||aab033=='7'){
			odin.setSelectValue('eaa035','1');
		}else{
			odin.setSelectValue('eaa035','2');
		}
		var grid1 = odin.ext.getCmp('ac20');
		for (var j = 0; j < grid1.store.getCount(); j++) {
			grid1.store.getAt(j).set('aab033', aab033);
		}
	}
	
	//设置补缴起止年月
	function setDate(){
		var eaz036 = document.all.eaz036.value;
		var eaz037 = document.all.eaz037.value;
		if(eaz036 == null){
			eaz036 = "";
		}
		if(eaz037 == null){
			eaz037 = "";
		}
		var grid1 = odin.ext.getCmp('ac20');
		for (var j = 0; j < grid1.store.getCount(); j++) {
			grid1.store.getAt(j).set('eaz036', eaz036);
			grid1.store.getAt(j).set('eaz037', eaz037);
		}
	}
	
	function doRemoveAll(){
		odin.doFilterGridCueData(Ext.getCmp('ac20'),doFilterCheck);	
	}
	
	function doFilterCheck(record,id){
		var check = record.get('check');
    	return check;
	}
	
	function doAddAll(){
		odin.doClearFilter(Ext.getCmp('ac20'));
	}
	
	//双击增加一行	
	function addrow(grid,rowIndex,e){
		var record=grid.store.data.itemAt(rowIndex);
		document.all.grid_aaz157.value = record.data.aaz157;
		document.all.grid_aaz159.value = record.data.aaz159;
		document.all.aac003.value = record.data.aac003;
		document.all.grid_aae140.value = record.data.aae140;
		document.all.grid_ezd001.value = record.data.ezd001;
		document.all.grid_aic020.value = record.data.aic020;
		document.all.grid_eaa048.value = record.data.eaa048;
		document.all.grid_aaz289.value = record.data.aaz289;
		document.all.grid_aab033.value = record.data.aab033;
		odin.confirm('是否增加一行',showResult,'提示');	//提示是否增加一行
	}
	
		function showResult(btn){
		if(btn == "ok"){
			var aaz001 = document.all.aaz001.value;
			var aac001 = document.all.aac001.value;
			var aaz157 = document.all.grid_aaz157.value;
			var aaz159 = document.all.grid_aaz159.value;
			var aac003 = document.all.aac003.value;
			var aae140 = document.all.grid_aae140.value;
			var ezd001 = document.all.grid_ezd001.value;
			var aic020 = document.all.grid_aic020.value;
			var eaa048 = document.all.grid_eaa048.value;
			var aaz289 = document.all.grid_aaz289.value;
			var aab033 = document.all.grid_aab033.value;
			//增加一行
			odin.addGridRowData('ac20',{check:true,aaz001:aaz001,aac001:aac001,aaz157:aaz157,aaz159:aaz159,aac003:aac003,aae140:aae140,ezd001:ezd001,aab033:aab033,aic020:aic020,eaa048:eaa048,aaz289:aaz289,eaz036:null,eaz037:null});
		}
	}
	




//计算应补缴信息
	function Calculate(){
		//alert(document.all.aaa116.value);
		var grid1data = odin.ext.getCmp('ac20').store.data;
		var flag = true;	//标志
		//判断是否输入补缴起始年月
		for(var i = 0; i < grid1data.length; i++){
			if(grid1data.itemAt(i).get('check') == true){
				if(grid1data.itemAt(i).get('eaz036') == null || grid1data.itemAt(i).get('eaz036') == ""){
					alert("请输入缴费起始年月");
					flag = false;
					break;
				}
				else if(grid1data.itemAt(i).get('eaz037') == null || grid1data.itemAt(i).get('eaz037') == ""){
					alert("请输入缴费结束年月");
					flag = false;
					break;
				}
				else if(grid1data.itemAt(i).get('eaz036') > grid1data.itemAt(i).get('eaz037')){
					alert("缴费起始年月不能大于缴费结束年月");
					flag = false;
					break;
				}
				if(grid1data.itemAt(i).get('ezd001')==null||grid1data.itemAt(i).get('ezd001')==''){
					alert("特殊标志不能为空！");
					flag = false;
					break;
				}
			}
		}
		//判断补缴年月是否重复
		for(var i = 0, j = 0; i < grid1data.length; i++){
			if(flag == false){
				break;
			}
			for(j = i + 1; j < grid1data.length; j++){
				//都被选择且险种一样是进行判断是否补缴年月重复
				if((grid1data.itemAt(i).get('check') == true) && (grid1data.itemAt(j).get('check') == true) && 
					(grid1data.itemAt(i).get('aae140') == grid1data.itemAt(j).get('aae140'))){
					//如果前一个结束年月在下一个起止年月之间或前一个开始年月在下一个起止年月之间
					//或者前一个开始年月小于后一个开始年月并且前一个起始年月大于后一个起始年月时提示补缴年月重复
					if(	(grid1data.itemAt(i).get('eaz037') >= grid1data.itemAt(j).get('eaz036') &&
						 grid1data.itemAt(i).get('eaz037') <= grid1data.itemAt(j).get('eaz037')) ||
					  	(grid1data.itemAt(i).get('eaz036') >= grid1data.itemAt(j).get('eaz036') &&
					  	 grid1data.itemAt(i).get('eaz036') <= grid1data.itemAt(j).get('eaz037')) ||
					  	(grid1data.itemAt(i).get('eaz036') <= grid1data.itemAt(j).get('eaz036') &&
					  	 grid1data.itemAt(i).get('eaz037') >= grid1data.itemAt(j).get('eaz037')) ){
						alert("缴费年月有重复！");
						flag = false;
						break;
					}
				}
			}
		}
		if(flag == true){
			var grid = odin.getGridJsonData("ac20");
			var aaa121 = document.all.aaa121.value;
			var aab033 = document.all.aab033.value;
			var aaa115 = document.all.aaa115.value;
			var eaz133 = document.all.eaz133.value;
			var eaa035 = document.all.eaa035.value;
			var aab034 = document.all.aab034.value;
			var aic020 = document.all.aic020.value;
			var aaa116 = document.all.aaa116.value;
			
			if(aic020=='1'){
				aic020=4746; 
				if(aaa116!="0"){
						document.all.aic008.value=4746*aaa116;
				}else{
						document.all.aic008.value=4746;
				}
			
			}
			/*
			else if(aic020=='2'){
				aic020=2406;
				if(aaa116!="0"){
						document.all.aic008.value=2406*aaa116;
				}else{
							document.all.aic008.value=2406;
				}
		
			}else if(aic020=='3'){
				aic020=4812;
				if(aaa116!="0"){
						document.all.aic008.value=4812*aaa116;
				}else{
								document.all.aic008.value=4812;
				}
			
			}else if(aic020=='4'){
				aic020=7218;
				if(aaa116!="0"){
						document.all.aic008.value=7218*aaa116;
				}else{
								document.all.aic008.value=7218;
				}
			
			}
			* */
			
			if(eaz133 == null || eaz133 == ""){
				alert("请输入汇总方式");
			}
			else if(aab033 == null || aab033 == ""){
				alert("请输入征收方式");
			}
			else{
				lowEndowmentcalculate(grid, aaa121,aaa115,eaa035,eaz133,aab034,aic020,aaa116,calculateSucc, null);
			}	
		}
	}
	
	//计算成功
	function calculateSucc(response){
		var grid2Store = odin.ext.getCmp("ac45").store;
		var grid2Data=new Array(response.data.length);
		for(var i=0; i<response.data.length; i++){
			grid2Data[i]=new odin.ext.data.Record({});
			grid2Data[i].data.aae140=response.data[i].aae140;
			grid2Data[i].data.ezd001=response.data[i].ezd001;
			grid2Data[i].data.aic020=Math.round(response.data[i].aic020*100)/100;
			grid2Data[i].data.eaa048=response.data[i].eaa048;
			grid2Data[i].data.aae020=response.data[i].aae020;
			grid2Data[i].data.aae021=response.data[i].aae021;
			grid2Data[i].data.aae022=response.data[i].aae022;
			grid2Data[i].data.aae023=response.data[i].aae023;
			grid2Data[i].data.aae024=response.data[i].aae024;
			grid2Data[i].data.aae025=response.data[i].aae025;
			grid2Data[i].data.aae026=response.data[i].aae026;
			grid2Data[i].data.aae027=response.data[i].aae027;
			grid2Data[i].data.aae028=response.data[i].aae028;
			grid2Data[i].data.aae029=response.data[i].aae029;
			grid2Data[i].data.eaz036=response.data[i].eaz036;
			grid2Data[i].data.eaz037=response.data[i].eaz037;
			grid2Data[i].data.eac003=response.data[i].eac003;
			grid2Data[i].data.aic020_s=Math.round((response.data[i].aic020/response.data[i].eac003)*100)/100;
			grid2Data[i].data.aae058_s=Math.round((response.data[i].aae021+response.data[i].aae023+response.data[i].aae025+response.data[i].aae027+response.data[i].aae029)*100)/100;
			grid2Data[i].data.aae058=Math.round((response.data[i].aae020+response.data[i].aae022+response.data[i].aae024+response.data[i].aae026+response.data[i].aae028)*100)/100;
		}
		grid2Store.removeAll();
  		grid2Store.add(grid2Data);
  		documpute = true;
	}
	
	
	//保存补缴申请
	function Save(){
		odin.getGridJsonData("ac20");
		odin.submit(specialperson_wanghForm, saveSuccess, null);
	}
	var sno=null;		
	//保存成功
	function saveSuccess(rm){
		sno=rm.data;
		//alert(sno);
    	odin.confirm("保存成功，,是否打印单据",doOtherSucc,"提示");
	}
	function doOtherSucc(btn)
	{		
		 if(btn=="ok"){
		 	    checkAc38Info(aac001, checkAc38InfoSuess,null); 
		 }else{
		 	odin.reset();
		 }	
	}
	
	function checkAc38InfoSuess(response){
			if(response.data=="1"){
				odin.confirm("该人有居保的抵扣数据,是否打印个人和业务单据",doOtherInfo,"提示");
			}else if(response.data=="2"){
				odin.alert("该人有土征2000/8000的抵扣数据,是否打印个人和业务单据",doOtherInfo,"提示");
			}else{
				odin.billPrint("JX01010921","","sno "+sno,true);//业务存根
				odin.billPrint("JX0100922","","sno "+sno,true);//个人
//				odin.billPrint("JX01010923","","sno "+sno,true);//财务联
				odin.billPrint("JX01019004","","sno "+sno,true);//财政联
				odin.reset();
			}
   }
   
   
function doOtherInfo(btn)
	{
		
		if(btn=="ok"){	
			odin.billPrint("JX0100922","","sno "+sno,true);//个人联
			odin.billPrint("JX01010921","","sno "+sno,true);//业务存根
		}
		odin.reset();
   	
	}
	
	function setAic020(){
		var aab034 =  document.all.aab034.value;
		var aaa116 = document.all.aaa116.value;
		if(aab034=="1"){
				odin.setSelectValue('aic020',"1");
				if(aaa116!="0"){
						document.all.aic008.value=3277*aaa116;
				}else{
						document.all.aic008.value=3277;
				}
		}
	}

