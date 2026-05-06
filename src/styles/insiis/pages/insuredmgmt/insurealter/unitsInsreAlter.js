     function clear(){
     	odin.reset();
     }
     
     function query(){}
     
     function compute(){}
     
     
      //////////////////校验单位的参保状态////////////////
          var aaz001;
	function checkUnitsInsuresState(response)
	{	
			var ab02Store=Ext.getCmp("ab02").store;
			 		ab02Store.removeAll();
				var ab03Store=Ext.getCmp("ab03").store;
		 		ab03Store.removeAll();
		
		aaz001=response.data.aaz001;
		             document.all.aab001_.value=response.data.aab001;
                document.all.aab004_.value=response.data.aab004;
		document.all.aaz001.value=aaz001;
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
		
		
  		
  		 odin.ext.getCmp('ac01').stopEditing(); 
      	odin.getGridJsonData("ac01"); 
      	 odin.ext.getCmp('ab02').stopEditing(); 
      	odin.getGridJsonData("ab02"); 
      	 odin.ext.getCmp('ab03').stopEditing(); 
      	odin.getGridJsonData("ab03"); 
  		odin.submit(document.unitsInsreAlter_wanghForm,saveSuccess,checkOrgInsureStateFail);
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
	

