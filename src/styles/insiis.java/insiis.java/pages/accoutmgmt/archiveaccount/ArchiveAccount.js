function getPerInfo(response){
		var aac001=response.aac001;
		var eac001=response.eac001;
		var aac003=response.aac003;
		var aae135=response.aae135;
		document.all.aac001.value = aac001;
		document.all.eac001.value = eac001;
		document.all.aac003.value = aac003;
		document.all.aae135.value = aae135;
	}
	function search()
	{
		var aac001=document.all.aac001.value;
		if(aac001!=null&&aac001!=''){
			var aaa119=document.all.aaa119.value;
			getOldAgeAccountInfo(aac001,aaa119,getOldAgeAccountInfoSuccess,null);
		}
		else{
			alert('请选择人员');
			return false;
		}
	}
	
	///////////////////人员养老年度账户和人员养老实时账户/////////////////////////
	function  getOldAgeAccountInfoSuccess(response){
 		//人员养老年度账户
  		var oldageYearStore=Ext.getCmp("grid4").store;
  		var oldageYearData=new Array();
  		for(var i=0;i<response.data.ic02Lst.length;i++){
  			oldageYearData[i]=new Ext.data.Record({});		
            oldageYearData[i].data.aaz117=response.data.ic02Lst[i].aaz117;	
            oldageYearData[i].data.aaa119=response.data.ic02Lst[i].aaa119;	
  			oldageYearData[i].data.aae001=response.data.ic02Lst[i].aae001; 
            oldageYearData[i].data.flag='old';	 
  			oldageYearData[i].data.eac040=response.data.ic02Lst[i].eac040;						
  			oldageYearData[i].data.lastYearMoney=response.data.ic02Lst[i].lastyearmoney;//上年末累计储存额
  			oldageYearData[i].data.lastYearPersonMoney=response.data.ic02Lst[i].lastyearpersonmoney;//上年末累计储存额个人部分
  			oldageYearData[i].data.lastYearAccrual=response.data.ic02Lst[i].lastyearaccrual;//上年末累计储存额利息
  			oldageYearData[i].data.lastYearPersonAccrual=response.data.ic02Lst[i].lastyearpersonaccrual;//上年末累计储存额利息个人部分			
  			oldageYearData[i].data.payBase=response.data.ic02Lst[i].paybase;//本年缴费基数
  			oldageYearData[i].data.payMonths=response.data.ic02Lst[i].paymonths;//本年缴费月数			
  			oldageYearData[i].data.thisYearMoney=response.data.ic02Lst[i].thisyearmoney;//本年累计储存额
  			oldageYearData[i].data.thisYearPersonMoney=response.data.ic02Lst[i].thisyearpersonmoney;//本年末累计储存额个人部分			
            oldageYearData[i].data.thisYearAccrual=response.data.ic02Lst[i].thisyearaccrual;//本年末累计储存额利息 
            oldageYearData[i].data.thisYearPersonAccrual=response.data.ic02Lst[i].thisyearpersonaccrual;//本年末累计储存额利息个人部分 
            oldageYearData[i].data.laterYearMoney=response.data.ic02Lst[i].lateryearmoney;//年末累计储存额
  			oldageYearData[i].data.laterYearPersonMoney=response.data.ic02Lst[i].lateryearpersonmoney;//年末累计储存额个人部分
  			oldageYearData[i].data.eia001=response.data.ic02Lst[i].eia001;
  			oldageYearData[i].data.eac038=response.data.ic02Lst[i].eac038;
  			oldageYearData[i].data.eic209=response.data.ic02Lst[i].eic209;
  			oldageYearData[i].data.eic208=response.data.ic02Lst[i].eic208;
  			oldageYearData[i].data.eac058=response.data.ic02Lst[i].eac058;
  		}
  		oldageYearStore.removeAll();
  		oldageYearStore.add(oldageYearData);
	}
	function save()
	{
		odin.ext.getCmp('grid4').stopEditing(); 
        odin.getGridJsonData("grid4");
	 	odin.submit(document.ArchiveAccountForm,saveSuccess,null);
	}
	function saveSuccess()
	{
		alert('保存成功');
		clear();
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
        
      	var sel_data;
		if (odin.cueSelectArrayData.length > 0) {
			eval("window." + field + "_select = odin.cueSelectArrayData; ");
		}
        if(eval("window."+field+"_select")){
            sel_data  = eval(field+"_select");
            for(i=0;i<sel_data.length;i++){
                if(sel_data[i][1] == value){
                	data.itemAt(row).set(field,sel_data[i][0]);
                	if(sel_data[i][0]!=value){
                		data.itemAt(row).set('flag','update');
				        if(sel_data[i][0]=='5'){
					        for(var i=row+1;i<data.length;i++){
				        		data.itemAt(i).set('flag','update');
				        		data.itemAt(i).set('eac040','5');
					        }
				        }
				        else
					        if(originalValue=='5'){
						        for(var j=0;j<row;j++){
						        	if(data.itemAt(j).get('eac040')=='5'){
						        		data.itemAt(j).set('flag','update');
						        		data.itemAt(j).set('eac040','0');
						        	}
						        }
					        }
                	}
                }
            }
        }
   }
	function clear()
	{
		odin.reset();
	}

