	/**
	 * 打开导入excel文件并处理业务的窗口
	 */
	function doImpExcelData(){
		//odin.ext.getCmp('impWin').show(odin.ext.getCmp('impWin'));
		odin.showWindowWithSrc('impWin',contextPath+"/sys/excel/impExcelWindow.jsp");
	}
	
	/**
	 * 打开导出excel文件的窗口
	 */
	function doEmpExcelData(){
		//odin.ext.getCmp('impWin').show(odin.ext.getCmp('impWin')); 
		odin.showWindowWithSrc('expWin',contextPath+"/sys/excel/expExcelWindow.jsp");
	}
	function doSave(){
		/*
		if (odin.checkValue(document.userTestForm)) { //校验通过方能提交给后台
		    alert('所有检验都已经通过！');
			//odin.submit(document.userTestForm, doSuccess, null);
		}
		*/
		odin.submit(document.userTestForm, doSuccess, null);
	}
	function doCheckIDCard(value){
		if(value=="123") return true;
		odin.setInvalidMsg('useridcard','您的身份证号码真的不对呀！');
		return false;
	}
	/**
	 * 测试：对form表单里的元素进行非空通用校验
	 * @param {Object} userTestForm
	 */
	var cueCheckObj = null;
	function checkValue(userTestForm){
		var eles = userTestForm.elements;
		for(i=0;i<eles.length;i++){
			var obj = eles[i];
			if(obj.required && obj.required == "true"){		
				if(obj.value==""){
					cueCheckObj = obj;
					odin.alert(obj.label+"不能为空！",doFocus);
					return false;
				}
			}
		}
	}
	function doFocus(){
		if(cueCheckObj!=null&&cueCheckObj){
			cueCheckObj.focus();
			cueCheckObj = null;
		}
	}
	function doSuccess(response){
  		odin.alert("增加用户已经"+response.data);
		doGetUserGridData();
		
  	} 
	function doQuery(value){
		var request;
		if(value&&value!=""){
			request = odin.Ajax.request(contextPath+"/pages/jinwei/userAction.do?method=query",{usercode:value},doSuccessFun,null,false);
		}
		//alert(request.responseText);          
	}
	function doQueryByCommQ(value){
		var request;
		//alert(1);
		var params = {};
		sql = " from JinweiTestUser user where user.usercode='"+value+"' order by user.usercode ";
		params.querySQL = sql;
		params.sqlType = "HQL";
		if(value&&value!=""){
			request = odin.Ajax.request(contextPath+"/common/commQueryAction.do?method=query",params,doCommQSuccFun,null);
		}
	}
	function doCommQSuccFun(response){
		//alert(Ext.encode(response.data));
		var data  = response.data.data[0];
		if (data) {
			document.all('id').value = data.id;
			document.all('useridcard').value = data.useridcard;
			document.all('username').value = data.username;
			odin.setSelectValue('usersex', data.usersex);
			document.all('userbirthday').value = odin.Ajax.formatDate(data.userbirthday);
		    //odin.alert(document.all('userbirthday').value);
		}else{
			document.all('id').value = "";
		} 
		
	}                    
	function doSuccessFun(response){
		//alert(Ext.encode(response.data));
		var data  = response.data;
		if (data) {
			document.all('id').value = data.id;
			document.all('useridcard').value = data.useridcard;
			document.all('username').value = data.username;
			odin.setSelectValue('usersex', data.usersex);
			document.all('userbirthday').value = odin.Ajax.formatDate(data.userbirthday);
		    //odin.alert(document.all('userbirthday').value);
		}else{
			document.all('id').value = "";
		} 
		
	}
	function doRDbClick(){
		var selectObj = Ext.getCmp('usergrid').getSelectionModel().getSelections();
		if(selectObj.length==1){
			var data = selectObj[0];
			document.all('usercode').value = data.get('usercode');
			document.all('id').value = data.get('id');
			document.all('useridcard').value = data.get('useridcard');
			document.all('username').value = data.get('username');
			odin.setSelectValue('usersex', data.get('usersex'));
			document.all('userbirthday').value = odin.Ajax.formatDate(data.get('userbirthday'));
		}
	}
	function doFormatBirthDay(value, params, record, rowIndex, colIndex, ds){
		return odin.Ajax.formatDate(value);
	}
	function doAccUserSex(value, params, record, rowIndex, colIndex, ds){
		if(value=="1" || value ==1){
			return "<font color=red>男</font>"
		}else if(value=="2" || value ==2){
			return "<font color=gree>女</font>";
		}else{
			return "";
		}
	}
	function doFilterData(record,id){
		var usersex = record.get('usersex');
		if(usersex=="1"){
			return true;
		}else{
			return false;
		}
	}
	function changeToUrl(value, params, record,rowIndex,colIndex,ds){
        return "<a href='javascript:void(0)'>"+value+"</a>";
    }
	function doGetUserGridData(sql){
		var params = {};
		if(!sql||sql==""){
			sql = " from JinweiTestUser user order by user.usercode ";
		}
		params.querySQL = sql;
		params.sqlType = "HQL";
		odin.loadPageGridWithQueryParams('usergrid',params);
	}
	function doSetData(){
		Ext.getCmp('usergrid').store.getAt(0).set('username','name123');
		odin.doFilterGridCueData(Ext.getCmp('usergrid'),doFilterData);
		//alert(Ext.getCmp('usergrid').store.getCount());
	}
	function doGetAllData(){
		odin.doClearFilter(Ext.getCmp('usergrid'));
		//alert(Ext.getCmp('usergrid').store.getCount());
	}
	function doIsPrint(){
		odin.confirm("是否打印单据？",doPrint);
	}
	function doPrint(btn){
		if (btn=="ok") {
			odin.billPrint("1249270000","","HDYWLSH 1593528",true);
		}
	}
	function doIsDelete(){
		odin.confirm("是否要删除选中的人员信息？",doDelete);
	}
	function doDelete(btn){
		if(btn=="ok"){
			var selectObj = Ext.getCmp('usergrid').getSelectionModel().getSelections();
			if(selectObj.length>0){
				var id = "";
				for(i=0;i<selectObj.length;i++){
					if(i==0){
						id += selectObj[i].get('id');
					}else{
						id += "," + selectObj[i].get('id');
					}
					if(document.all('usercode').value == selectObj[i].get('usercode')){
						document.all('id').value = "";
						//alert(document.all('id').value);
					}
				}
				//alert(id);
				odin.Ajax.request(contextPath+"/pages/jinwei/userAction.do?method=delete",{id:id},doDeleteSuccessFun,null);
			}else{
				odin.info('请先选好人员再进行删除！');
			}
		}
	}
	function doDeleteSuccessFun(response){
		odin.alert(response.mainMessage); 
		doGetUserGridData();   
	}
	var state = 0; //表格的折叠状态，0：表示人员编辑表已折叠和不可见，1：相反
	function doGridChange(){
		 var addGrid = Ext.getCmp('addUsersGrid');
		 var userGird = Ext.getCmp('usergrid');
		 if(state==0){
		 	setTimeout(doExpandAndHide,10);
			setTimeout(doShowAndExpand,1000);
			state = 1;
		 }else{
		 	setTimeout(doExpandAndHide,10);
			setTimeout(doShowAndExpand,1000);
			state = 0;
		 }
	}
	function doShowAndExpand(grid){
		var grid;
		if(state==0){
			grid = Ext.getCmp('usergrid');
		}else{
			grid = Ext.getCmp('addUsersGrid');
		}
		grid.show();
		setTimeout(doExpand,100);
	}
	function doExpandAndHide(grid){
		var grid;
		if(state==0){
			grid = Ext.getCmp('addUsersGrid');
		}else{
			grid = Ext.getCmp('usergrid');
		}
		grid.expand(new Boolean(false));
		setTimeout(grid.hide(),900);
	}
	function doExpand(){
		var grid;
		if(state==0){
			grid = Ext.getCmp('usergrid');
		}else{
			grid = Ext.getCmp('addUsersGrid');
		}
		grid.expand(new Boolean(true));
	}
	function doAddRowForEdit(){
		odin.addGridRowData('addUsersGrid');
	}


