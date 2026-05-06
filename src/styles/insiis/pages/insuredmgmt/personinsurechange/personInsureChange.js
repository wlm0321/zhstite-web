     function clear(){
     	odin.reset();
     }
     
     function resetPersonInfo(){
     	
     }
     
     function query(){
     	var addStore2 = Ext.getCmp('ab03').store;
    	 addStore2.removeAll();
		
			doRemoveAll();
			
			var list1Store=Ext.getCmp("ab02").store;
			if(list1Store.data.length==0){
  				alert("人员变更的险种没有，请不要点击查询");
  				return false;
  			}
			
			var list1Json = odin.getGridJsonData("ab02");
			var aaz001s=document.all.aaz001.value;
			if(aaz001s!=null&&aaz001s!=''){
				checkUnitsInsureStatetwo(aaz001s,list1Json,findUnitsInfoSuccess,checkFail);
			}else{
				alert("请先输入人员");	
			}
     }
     
     function doRemoveAll(){
		odin.doFilterGridCueData(Ext.getCmp('ab02'),doFilterCheck);	
//		var j=0;
//		var listAc02Data=new Array();
//		var ab02Store=Ext.getCmp("ab02").store;
//		alert(ab02Store.data.length);
//		if(ab02Store.data.length==0){
//			alert("人员变更的险种没有，请不要点击查询");
//			return false;
//		}else{
//			for(var i=0;i<ab02Store.data.length;i++){
//				alert(ab02Store[i].data.check2);
//				if(ab02Store[i].data.check2==true){
//					listAc02Data[j].data.check2=ab02Store[i].data.check2;
//					listAc02Data[j].data.aae140=ab02Store[i].data.aae140;
//					listAc02Data[j].data.ezd001=ab02Store[i].data.ezd001;
//					listAc02Data[j].data.aab033=ab02Store[i].data.aab033;
//					listAc02Data[j].data.aaz289=ab02Store[i].data.aaz289;
//					j=j+1;
//				}
//			}
//			ab02Store.removeAll();
//  			ab02Store.add(listAc02Data);
//		}
	}
	
	function doAddAll(){
		odin.doClearFilter(Ext.getCmp('ab02'));
	}
	
	function doFilterCheck(record,id){
		var check = record.get('check2');
    	return check;
	}
     
     function findUnitsInfoSuccess(response){
		  var addStore2 = Ext.getCmp('ab03').store;
    	 addStore2.removeAll();
		
		var list2Store=Ext.getCmp("ab03").store;
  		var list2Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			list2Data[i]=new Ext.data.Record({});
  			list2Data[i].data.check1=true;
  			list2Data[i].data.aae140=response.data[i].aae140;
  			list2Data[i].data.aaz289=response.data[i].aaz289;
  			list2Data[i].data.ezd001=response.data[i].ezd001;
  			list2Data[i].data.aab033=response.data[i].aab033;
  		} 
  		list2Store.removeAll();
  		list2Store.add(list2Data);
	}
     
     function compute(){}
     
     
      //////////////////校验单位的参保状态////////////////
          var aaz001;
	function checkUnitsInsuresState(response)
	{	
		//alert(document.all.aac001.value);
		document.all.checked.disabled=false;
		document.all.checked.checked=false;
		if(document.all.aac001.value!=""){
			//alert("单位功能需重置页面!");
			//odin.reset();
			intelligentSearch_clear();
			document.all.aac001.value = "";
			var ac01Store=Ext.getCmp("ac01").store;
			ac01Store.removeAll();
		}
			var ab02Store=Ext.getCmp("ab02").store;
			 		ab02Store.removeAll();
				var ab03Store=Ext.getCmp("ab03").store;
		 		ab03Store.removeAll();
		
		aaz001=response.data.aaz001;
		             document.all.aab001_.value=response.data.aab001;
                document.all.aab004_.value=response.data.aab004;
		document.all.aaz001.value=aaz001;
		//alert(response.data.aab001);
		//alert(response.data.aab004);
		//alert(response.data.aaz001);
    	if(aaz001!=""){    	
    	    checkUnitsInsureState(aaz001,checkOrgInsuresStateSuccess,checkOrgInsureStateFail);	 
    	}
	}
	
	/////////////////////校验单位的参保状态回调成功//////////////////////////
	function checkOrgInsuresStateSuccess(response){
		
		var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check2=false;
  			ab02Data[i].data.aae140=response.data[i].aae140;
  			ab02Data[i].data.ezd001=response.data[i].ezd001;
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
  			ab02Data[i].data.aab033=response.data[i].aab033;	
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
  		
  		var ab03Store=Ext.getCmp("ab03").store;
  		var ab03Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab03Data[i]=new Ext.data.Record({});
  			ab03Data[i].data.check1=false;
  			ab03Data[i].data.aae140=response.data[i].aae140;
  			ab03Data[i].data.ezd001=response.data[i].ezd001;
  			ab03Data[i].data.aaz289=response.data[i].aaz289;
  			ab03Data[i].data.aab033=response.data[i].aab033;	
  		} 
  		ab03Store.removeAll();
  		ab03Store.add(ab03Data);
  		
  		
	}
	
	
	//////////////////校验单位的参保状态回调失败///////////////////////////
	function checkOrgInsureStateFail(response){
		odin.showErrorMessage(response);
		//odin.reset();
	}
                 	////////////控制日期格式////////////
 function time(){
	var data=SysParam.opym;
	document.all.aae035.value=data;
}


   //////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
     	if(aaz001==null){
     		alert("请先查询单位！");
     		odin.reset();
     		return;
     	}
     	var aa=false;
     	var ab02Store=Ext.getCmp("ab02").store;
		for(i=0;i<ab02Store.data.length; i++){
			if(ab02Store.data.itemAt(i).get("check2")!=null && ab02Store.data.itemAt(i).get("check2")!=false && ab02Store.data.itemAt(i).get("check2")!="0"){
					aa=true;
					break;
			}
		}
		if(aa==false){
			alert("没有要变更的险种，请先勾选");
			odin.reset();
  			return false;
		}


		var gridData=readExcel("3");
 		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array();
  		var date=new Date();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			ac01Data[i]=new Ext.data.Record({}); 
	            ac01Data[i].data.check=true;
	            ac01Data[i].data.num=gridData[i][0];//序号
	  			ac01Data[i].data.aac003=gridData[i][1];//姓名
	  			ac01Data[i].data.aae135=gridData[i][2];//身份证
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        var ac01Json = odin.getGridJsonData("ac01");
        var ab02Json = odin.getGridJsonData("ab02");
        checkPersonBatchInsure(ac01Json,aaz001,ab02Json,checkPersonBatchInsureSuccess,checkfail);  
	 }
	 
	 function checkfail(response){
	 	odin.showErrorMessage(response);
		//odin.reset();
	 }
	 
	  /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
  		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i]=new Ext.data.Record({}); 	
            ac01Data[i].data.check=response.data[i].check;
            ac01Data[i].data.num=Ext.getCmp("ac01").store.data.itemAt(i).get('num');//序号
     		ac01Data[i].data.aac001=response.data[i].aac001;//人员ID
	  		ac01Data[i].data.aac003=response.data[i].aac003;//姓名
	  		ac01Data[i].data.aae135=response.data[i].aae135;//身份证
	  		ac01Data[i].data.eac001=response.data[i].eac001;//身份证
  			ac01Data[i].data.error=response.data[i].error;
  		
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
	 
	  function expExcelData(){
		expExcel("ac01");	
     }
     
     
     
      /////////////////////选中标记///////////////////////////	
    var num=1;
    function changeFlag(){
       num++;
	   if(num%2==0){
	      document.all.checked.checked=true;
	      if(aaz001!=""){
	      	var aa=false;
	      	var ab02Store=Ext.getCmp("ab02").store;
			for(i=0;i<ab02Store.data.length; i++){
				if(ab02Store.data.itemAt(i).get("check2")!=null && ab02Store.data.itemAt(i).get("check2")!=false && ab02Store.data.itemAt(i).get("check2")!="0"){
					aa=true;
					break;
				}
			}
			if(aa==true){
				 var ab02Json = odin.getGridJsonData("ab02");
				  getPersonInfoByAaz001(aaz001,ab02Json,PersonBatchInsureSuccess,checkOrgInsureStateFail);
			}else{
				alert("请在单位险种中先勾选要变更的险种");
				document.all.checked.checked=false;
				return false;
			}
	      }else{
	     		document.all.checked.checked=false;
		   	  num=1;
		   	  var ac01Store=Ext.getCmp("ac01").store;
		   	  ac01Store.removeAll();
		   	  alert("请先选择险种！");
		   	  return false;
	      }
	   }else{
	   	     document.all.checked.checked=false;
	   	  num=1;
	   	  var ac01Store=Ext.getCmp("ac01").store;
	   	  ac01Store.removeAll();
	   }
    } 
     
     
     //对勾选的险种进行联动
     function checkBoxClick(rowIndex,colIndex,dataIndex,grid){
		var personStore=Ext.getCmp("ab02").store;
		var check1=personStore.data.itemAt(rowIndex).get('check2');
		var aae140=personStore.data.itemAt(rowIndex).get('aae140');
		var aaz289=personStore.data.itemAt(rowIndex).get('aaz289');
		var flag1=0;
		if(check1==true){
			for(var i=0;i<personStore.data.length;i++){
				var check=personStore.data.itemAt(i).get('check2');
				if(check==true){
					flag1=flag1+1;
				}
			}
		}
		
		if(flag1==1){
			if(aae140=='20'&&check1==true){
				if(aaz289==2001||aaz289==2004||aaz289==2003){
					var personStores=Ext.getCmp("ab02").store;
					for(var h=0;h<personStores.data.length;h++){
						var aae140s=personStores.data.itemAt(h).get('aae140');
						var aaz289s=personStores.data.itemAt(h).get('aaz289');
						if((aae140s=='21'&&aaz289s==2101)||(aae140s=='22'&&aaz289s==2201)||(aae140s=='23'&&aaz289s==2301)){
							personStores.data.itemAt(h).set('check2',true);
						}
					}
				}else if(aaz289==2002||aaz289==2005){
					var personStores=Ext.getCmp("ab02").store;
					for(var h=0;h<personStores.data.length;h++){
						var aae140s=personStores.data.itemAt(h).get('aae140');
						var aaz289s=personStores.data.itemAt(h).get('aaz289');
						if((aae140s=='21'&&aaz289s==2101)||(aae140s=='22'&&aaz289s==2202)||(aae140s=='23'&&aaz289s==2303)){
							personStores.data.itemAt(h).set('check2',true);
						}
					}
				}else if(aaz289==2006||aaz289==2007||aaz289==2008){
					var personStores=Ext.getCmp("ab02").store;
					for(var h=0;h<personStores.data.length;h++){
						var aae140s=personStores.data.itemAt(h).get('aae140');
						var aaz289s=personStores.data.itemAt(h).get('aaz289');
						if((aae140s=='21'&&aaz289s==2102)){
							personStores.data.itemAt(h).set('check2',true);
						}
					}
				}
			}
		}else if(flag1!=1&&flag1!=0){
			odin.alert("一次只允许一种险种变更");
			personStore.data.itemAt(rowIndex).set('check2',false);
			return false;
		}
		
	}
     
     
      //对勾选的险种进行联动
     function checkBoxClick1(rowIndex,colIndex,dataIndex,grid){
		var personStore=Ext.getCmp("ab03").store;
		var check1=personStore.data.itemAt(rowIndex).get('check1');
		var aae140=personStore.data.itemAt(rowIndex).get('aae140');
		var aaz289=personStore.data.itemAt(rowIndex).get('aaz289');
		var flag1=0;
		if(check1==true){
			for(var i=0;i<personStore.data.length;i++){
				var check=personStore.data.itemAt(i).get('check1');
				if(check==true){
					flag1=flag1+1;
				}
			}
		}
		
		if(flag1==1){
			if(aae140=='20'&&check1==true){
				if(aaz289==2001||aaz289==2004||aaz289==2003){
					var personStores=Ext.getCmp("ab03").store;
					for(var h=0;h<personStores.data.length;h++){
						var aae140s=personStores.data.itemAt(h).get('aae140');
						var aaz289s=personStores.data.itemAt(h).get('aaz289');
						if((aae140s=='21'&&aaz289s==2101)||(aae140s=='22'&&aaz289s==2201)||(aae140s=='23'&&aaz289s==2301)){
							personStores.data.itemAt(h).set('check1',true);
						}
					}
				}else if(aaz289==2002||aaz289==2005){
					var personStores=Ext.getCmp("ab03").store;
					for(var h=0;h<personStores.data.length;h++){
						var aae140s=personStores.data.itemAt(h).get('aae140');
						var aaz289s=personStores.data.itemAt(h).get('aaz289');
						if((aae140s=='21'&&aaz289s==2101)||(aae140s=='22'&&aaz289s==2202)||(aae140s=='23'&&aaz289s==2303)){
							personStores.data.itemAt(h).set('check1',true);
						}
					}
				}else if(aaz289==2006||aaz289==2007||aaz289==2008){
					var personStores=Ext.getCmp("ab03").store;
					for(var h=0;h<personStores.data.length;h++){
						var aae140s=personStores.data.itemAt(h).get('aae140');
						var aaz289s=personStores.data.itemAt(h).get('aaz289');
						if((aae140s=='21'&&aaz289s==2102)){
							personStores.data.itemAt(h).set('check1',true);
						}
					}
				}
			}
		}else if(flag1!=1&&flag1!=0){
			odin.alert("一次只允许一种险种变更");
			personStore.data.itemAt(rowIndex).set('check1',false);
			return false;
		}
		
	}
     
     
     
      /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function PersonBatchInsureSuccess(response){
  		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i]=new Ext.data.Record({}); 	
            ac01Data[i].data.check=true;
            ac01Data[i].data.num=i;//序号
     		ac01Data[i].data.aac001=response.data[i].aac001;//人员ID
	  		ac01Data[i].data.aac003=response.data[i].aac003;//姓名
	  		ac01Data[i].data.aae135=response.data[i].aae135;//身份证
	  		ac01Data[i].data.eac001=response.data[i].eac001;
  			ac01Data[i].data.error=response.data[i].error;
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
     
     
     function save(){
	    var list1Store=Ext.getCmp("ac01").store;
  		if(list1Store.data.length==0){
  			alert("没有人员，请先选择再点击保存");
  			return false;
  		}
  		var list2Store=Ext.getCmp("ab02").store;
  		if(list2Store.data.length==0){
  			alert("单位变更前的险种没有，请不要点击保存");
  			return false;
  		}
  		var list3Store=Ext.getCmp("ab03").store;
  		if(list3Store.data.length==0){
  			alert("单位变更后的险种没有，请不要点击保存");
  			return false;
  		}
		
		var aa=false;
		for(i=0;i<list2Store.data.length; i++){
			if(list2Store.data.itemAt(i).get("check2")!=null && list2Store.data.itemAt(i).get("check2")!=false && list2Store.data.itemAt(i).get("check2")!="0"){
					aa=true;
					break;
				}
		}
		if(aa==false){
			alert("单位变更前的险种没有勾选，请不要点击保存");
  			return false;
		}
		var bb=false;
		for(i=0;i<list3Store.data.length; i++){
			if(list3Store.data.itemAt(i).get("check1")!=null && list3Store.data.itemAt(i).get("check1")!=false && list3Store.data.itemAt(i).get("check1")!="0"){
					bb=true;
					break;
				}
		}
		if(bb==false){
			alert("单位变更后的险种没有勾选，请不要点击保存");
  			return false;
		}
		var cc=false;
		for(i=0;i<list1Store.data.length; i++){
			if(list1Store.data.itemAt(i).get("check")!=null && list1Store.data.itemAt(i).get("check")!=false && list1Store.data.itemAt(i).get("check")!="0"){
					cc=true;
					break;
				}
		}
		
		
		if(cc==false){
			alert("人员没有勾选，请不要点击保存");
  			return false;
		}
		
		for(i=0;i<list2Store.data.length; i++){
			 for(j=0;j<list3Store.data.length; j++){
			 	if(list2Store.data.itemAt(i).get("check2")==true&&list3Store.data.itemAt(j).get("check1")==true){ 			 		
 			 		if(list2Store.data.itemAt(i).get("aae140").substring(0,1)!=list3Store.data.itemAt(j).get("aae140").substring(0,1)){
			 			alert("只能同一险种参保险种变更");
			 			return  false ;
			 		}
			 	}
			 }
		}
		for(i=0;i<list2Store.data.length; i++){
			 for(j=0;j<list3Store.data.length; j++){
			 	if(list2Store.data.itemAt(i).get("check2")==true&&list3Store.data.itemAt(j).get("check1")==true){
 			 		if(list2Store.data.itemAt(i).get("aaz289")==list3Store.data.itemAt(j).get("aaz289")){
			 			alert("请选择不同的缴费关系变更");
			 			return  false;
			 		}
			 	}
			 }
		}
   		 odin.ext.getCmp('ac01').stopEditing(); 
      	odin.getGridJsonData("ac01"); 
      	 odin.ext.getCmp('ab02').stopEditing(); 
      	odin.getGridJsonData("ab02"); 
      	 odin.ext.getCmp('ab03').stopEditing(); 
      	odin.getGridJsonData("ab03"); 
  		odin.submit(document.PersonInsureChangeForm,saveSuccess,checkOrgInsureStateFail);
	}
	
	   ////////////////////保存成功后回调成功////////////////////////////
	function saveSuccess(response){
		alert('保存成功');
		var addStore = Ext.getCmp('ac01').store;	
		var listData = new Array();  
		var j=0; 
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			if(check == false){
				listData[j]={};		
				listData[j].num=addStore.data.itemAt(i).get('num');	
				listData[j].aac001=addStore.data.itemAt(i).get('aac001');
				listData[j].aac003=addStore.data.itemAt(i).get('aac003');
				listData[j].aae135=addStore.data.itemAt(i).get('aae135');
				listData[j].eac001=addStore.data.itemAt(i).get('eac001');
				listData[j].error=addStore.data.itemAt(i).get('error');
				
				j++;
			   }	
		}
     	var addData = Array(j);
		for (var i = 0; i < j; i++) {
			addData[i] = new Ext.data.Record(listData[i]);
		}	
    	addStore.removeAll();
  		addStore.add(addData);
  		
  		var ac01Store = Ext.getCmp('ac01').store;	
  		if(ac01Store.data.length==0){
  			odin.reset();	
  		}
	}
	
//////////////////查找人员的险种信息/////////////////////
	
	var aac001;
	function findPersonInfo(response)
	{    
        aac001=response.aac001;
        //alert(aac001);
        document.all.aac001.value=aac001;
        //?
    	//document.all.eac001.value=response.eac001;
    	//document.all.aac003.value=response.aac003;
    	//document.all.aae135.value=response.aae135;

  		if(aac001!=""){   
    	    var addStore2 = Ext.getCmp('ac01').store;
	    	addStore2.removeAll();
	  		var list1Store=Ext.getCmp("ac01").store;
	  		var list1Data=new Array(1);
	  		for(var i=0;i<1;i++){	
	  			list1Data[i]=new Ext.data.Record({}); 	
	            list1Data[i].data.check=true;
	            list1Data[i].data.num=i;//序号
	     		list1Data[i].data.aac001=response.aac001;//人员ID
		  		list1Data[i].data.aac003=response.aac003;//姓名
		  		list1Data[i].data.aae135=response.aae135;//身份证
		  		list1Data[i].data.eac001=response.eac001;
	  			list1Data[i].data.error=response.error;
	  		} 
	  		list1Store.removeAll();
	  		list1Store.add(list1Data);
	  		//document.all.checked.checked=true;
	  		
    	    checkPersonIsRetireOrNot(aac001,checkSuess,checkFail); 	
    	    
    	}
    	
	}
	
	function checkSuess(response){
		//alert("1");
		if(response.data==true){
    		getUnitsInfo(aac001,findUnitsSuccess,findunitsFail); 
    	}else{
    		alert("该人员已经待退休或者退休，不能做人员险种关系变更");
    		odin.reset();
    	}
	}
	
	function findunitsFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }
    
	 function checkFail(response){
        odin.showErrorMessage(response);
    }
    
    function findUnitsSuccess(response){
    	
    	document.getElementById("aaa").style.display="none";
		document.all.aab001.value="";
		document.all.aab004_.value=response.data[0].value;
		document.all.aab004.value=response.data[0].value;
		document.all.aaz001.value=response.data[0].key;

		findInsureInfo(response);
    }
    
    var aaz001;
	function findInsureInfo(response){
 		aaz001=document.all.aaz001.value;
		if(aaz001==null){
			alert("请先选择单位！");
			return;
		}else{
			findPersonInsureInfo(aac001,aaz001,findInsureInfoSuccess,checkFail);
		}
	}
	
	function findInsureInfoSuccess(response){
		var addStore3 = Ext.getCmp('ab02').store;
    	addStore3.removeAll();
  		var list1Store1=Ext.getCmp("ab02").store;
  		var list1Data1=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			list1Data1[i]=new Ext.data.Record({});
  			list1Data1[i].data.check2=false;
  			list1Data1[i].data.aae140=response.data[i].aae140;
  			list1Data1[i].data.aaz289=response.data[i].aaz289;
  			list1Data1[i].data.ezd001=response.data[i].ezd001;
  			list1Data1[i].data.aab033=response.data[i].aab033;
  			list1Data1[i].data.aaz159=response.data[i].aaz159;
  			list1Data1[i].data.aaz157=response.data[i].aaz157;
  		} 
  		list1Store1.removeAll();
  		list1Store1.add(list1Data1);


 
  		var addStore5 = Ext.getCmp('ab03').store;
    	addStore5.removeAll();
  		var list1Store3=Ext.getCmp("ab03").store;
  		var list1Data3=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			list1Data3[i]=new Ext.data.Record({});
  			list1Data3[i].data.check1=false;
  			list1Data3[i].data.aae140=response.data[i].aae140;
  			list1Data3[i].data.aaz289=response.data[i].aaz289;
  			list1Data3[i].data.ezd001=response.data[i].ezd001;
  			list1Data3[i].data.aab033=response.data[i].aab033;
  			list1Data3[i].data.aaz159=response.data[i].aaz159;
  			list1Data3[i].data.aaz157=response.data[i].aaz157;
  		} 
  		list1Store3.removeAll();
  		list1Store3.add(list1Data3);
  		document.all.checked.checked=true;
  		document.all.checked.disabled=true;
	}
	

