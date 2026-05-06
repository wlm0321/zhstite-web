    function orgSearch(){
        var rs=OrgIntelligentSearch();
        if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
        	alert("无此单位");
        }
    }

	//查询组织的人员基本信息和缴费基数信息
	function search(){
		var aaz001 = document.all.aaz001.value;
		if(aaz001 == ""){
			alert("单位信息不能为空");
		}
		else{
			getBaseByAaz001(aaz001, searchSucc, null);
		}
	}
	
	function searchSucc(response){
		var contrbaseStore = Ext.getCmp('grid').store;
		var contrbaseData = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			contrbaseData[i] = new Ext.data.Record({});
			contrbaseData[i].data.check = true;
			contrbaseData[i].data.aaz157 = response.data[i].aaz157;	//保险明细ID
			contrbaseData[i].data.aac001 = response.data[i].aac001;	//人员ID
			contrbaseData[i].data.eac001 = response.data[i].eac001;	//社保编号			
			contrbaseData[i].data.aac003 = response.data[i].aac003;	//姓名
			contrbaseData[i].data.aae135 = response.data[i].aae135;	//身份证号
			contrbaseData[i].data.aae180 = response.data[i].aae180;	//原缴费基数
			contrbaseData[i].data.aac040 = 0;
 		}
 		contrbaseStore.removeAll();
 		contrbaseStore.add(contrbaseData);
	}
	
	//获取组织的申报基数信息
	function getsubmitbase(){
		var aaz001 = document.all.aaz001.value;
		if(aaz001 == ""){
			alert("单位信息不能为空");
		}
		else{
			getSubmitBase(aaz001, getSucc, null);
		}		
	}
	
	function getSucc(response){
		var contrbaseStore = Ext.getCmp('grid').store;
		var contrbaseData = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			contrbaseData[i] = new Ext.data.Record({});
			contrbaseData[i].data.check = true;
			contrbaseData[i].data.aaz157 = "0";
			contrbaseData[i].data.aac001 = "0";
			contrbaseData[i].data.eac001 = response.data[i].eac001;
			contrbaseData[i].data.aac003 = response.data[i].aac003;
			contrbaseData[i].data.aae135 = response.data[i].aae135;
			contrbaseData[i].data.aae180 = response.data[i].aae180;
			contrbaseData[i].data.aac040 = response.data[i].aac040;
 		}
 		contrbaseStore.removeAll();
 		contrbaseStore.add(contrbaseData);
	}
	
	//按递增比例生成
	function createbyscale(){
		var contrbasedata = Ext.getCmp('grid').store.data;
		var scale = document.all.scale.value;
		var aac040 = "";
		var contrbaseStore = Ext.getCmp('grid').store;
		var contrbaseData = new Array(contrbasedata.length);
		for(var i = 0; i < contrbasedata.length; i++){
			contrbaseData[i]=new Ext.data.Record({});
			contrbaseData[i].data.check = true;
			contrbaseData[i].data.aaz157 = contrbasedata.itemAt(i).get('aaz157');	//保险明细ID
			contrbaseData[i].data.aac001 = contrbasedata.itemAt(i).get('aac001');	//人员ID
			contrbaseData[i].data.eac001 = contrbasedata.itemAt(i).get('eac001');	//社保编号
			contrbaseData[i].data.aac003 = contrbasedata.itemAt(i).get('aac003');	//姓名
			contrbaseData[i].data.aae135 = contrbasedata.itemAt(i).get('aae135');	//身份证号
			contrbaseData[i].data.aae180 = contrbasedata.itemAt(i).get('aae180');	//缴费基数
			aac040 = contrbasedata.itemAt(i).get('aae180') * scale;
			contrbaseData[i].data.aac040 = Math.round(parseFloat(aac040)*100)/100;	//申报基数			
		}
		contrbaseStore.removeAll();
  		contrbaseStore.add(contrbaseData);
	}
	//按最低缴费基数生成
	function createbybase(){
		var grid = odin.getGridJsonData('grid');
		var year = document.all.aae012.value;	//年度
		if(year == ""){
			alert("年度不能为空");
		}
		else{
			getMinBase(year, grid, createbybaseSucc, null);
		}		
	}
	
	function createbybaseSucc(response){
		var contrbasedata = Ext.getCmp('grid').store.data;
		var contrbaseStore = Ext.getCmp('grid').store;
		var contrbaseData = new Array(contrbasedata.length);
		for(var i = 0; i < contrbasedata.length; i++){
			contrbaseData[i]=new Ext.data.Record({});
			contrbaseData[i].data.check = true;
			contrbaseData[i].data.aaz157 = contrbasedata.itemAt(i).get('aaz157');
			contrbaseData[i].data.aac001 = contrbasedata.itemAt(i).get('aac001');
			contrbaseData[i].data.eac001 = contrbasedata.itemAt(i).get('eac001');
			contrbaseData[i].data.aac003 = contrbasedata.itemAt(i).get('aac003');
			contrbaseData[i].data.aae135 = contrbasedata.itemAt(i).get('aae135');
			contrbaseData[i].data.aae180 = contrbasedata.itemAt(i).get('aae180');
			contrbaseData[i].data.aac040 = response.data[i];
		}
		contrbaseStore.removeAll();
  		contrbaseStore.add(contrbaseData);
	}
	//保存
	function save(){
		odin.getGridJsonData('grid');
		odin.submit(document.contrbasesubmitForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功！");
	}
	
	//盘片导入
	function excuteExcel(){
		var data = readExcel("5");
		var	gridStore = Ext.getCmp("grid").store;
  		var gridData = new Array();
        if(data != null){
	  		for(var i = 1; i < data.length; i++){
	  			gridData[i-1] = new Ext.data.Record({});
	  			gridData[i-1].data.check = true;	//选中
	  			gridData[i-1].data.eac001 = data[i][0];	//姓名
	  			gridData[i-1].data.aac003 = data[i][1];	//姓名
	  			gridData[i-1].data.aae135 = data[i][2];	//身份证
	  			gridData[i-1].data.aae180 = data[i][3];	//原缴费基数
				gridData[i-1].data.aac040 = data[i][4];	//缴费基数
	  		}
	  		gridStore.removeAll();
	  		gridStore.add(gridData); 
        }
	}
	
	function doreset(){
		odin.reset();
	}
	
	function clear(){
		doreset();
	}
	function query(){
		search();
	}
	function compute(){}

