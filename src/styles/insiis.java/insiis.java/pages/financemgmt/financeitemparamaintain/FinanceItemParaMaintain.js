	function openaaa121(){
		var a = document.all.aaa121.value;
		var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=AAA121&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		
		if(rs!=null){
			document.all.dis_aaa121.value = rs.value;
			document.all.aaa121.value = rs.key;
		}else{
			document.all.dis_aaa121.value = '';
			document.all.aaa121.value = '';
		}
	}
	
	function openaab019(){
		var a = document.all.aab019.value;
		var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=AAB019&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		
		if(rs!=null){
			document.all.dis_aab019.value = rs.value;
			document.all.aab019.value = rs.key;
		}else{
			document.all.dis_aab019.value = '';
			document.all.aab019.value = '';
		}
	}
	
	function openaab020(){
		var a = document.all.aab020.value;
		var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=AAB020&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		
		if(rs!=null){
			document.all.dis_aab020.value = rs.value;
			document.all.aab020.value = rs.key;
		}else{
			document.all.dis_aab020.value = '';
			document.all.aab020.value = ''
		}
	}
	
	function openaaa157(){
		var a = document.all.aaa157.value;
		var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=AAA157&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		
		if(rs!=null){
			document.all.dis_aaa157.value = rs.value;
			document.all.aaa157.value = rs.key;
		}else{
			document.all.dis_aaa157.value = '';
			document.all.aaa157.value = ''
		}
	}
	
	//获取财务项目核算参数信息
	function get(){
		var ead005 = document.all.ead005.value;
		if(ead005 == ""){
			alert("请输入账套编码");
		}
		else{
			getFinanceItemPara(ead005, getSucc, null);	//根据账套编码获取财务项目核算参数信息
		}
	}
	
	function getSucc(response){
		var ad23Store = Ext.getCmp('ad23').store;
		var ad23Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			ad23Data[i] = new Ext.data.Record({});
			ad23Data[i].data.ead174 = response.data[i].ead174;	//财务参数ID
			ad23Data[i].data.ead005 = response.data[i].ead005;	//账套编码
			ad23Data[i].data.ead145 = response.data[i].ead145;	//项目核算编码
			ad23Data[i].data.ead175 = response.data[i].ead175;	//编码名称
			ad23Data[i].data.aaa121_s = response.data[i].aaa121_s;	//业务类型名称
			ad23Data[i].data.aaa121 = response.data[i].aaa121;	//业务类型
			ad23Data[i].data.aab019_s = response.data[i].aab019_s;	//单位性质名称	
			ad23Data[i].data.aab019 = response.data[i].aab019;	//单位性质
			ad23Data[i].data.aab020_s = response.data[i].aab020_s;	//经济类型名称
			ad23Data[i].data.aab020 = response.data[i].aab020;	//经济类型
			ad23Data[i].data.aaa157_s = response.data[i].aaa157_s;	//基金款项名称
			ad23Data[i].data.aaa157 = response.data[i].aaa157;	//基金款项
		}
		ad23Store.removeAll();
		ad23Store.add(ad23Data);
	}
	
	//双击显示编辑
	function doubleclick(){
		var grid = Ext.getCmp('ad23');
		var record = grid.getSelectionModel().getSelections()[0];
		document.all.ead174.value = record.data.ead174;	//财务参数ID
		odin.setSelectValue('ead005', record.data.ead005);	//账套编码
		document.all.ead145.value = record.data.ead145;	//项目核算编码
		document.all.ead175.value = record.data.ead175;	//编码名称
		document.all.dis_aaa121.value = record.data.aaa121_s;	//业务类型名称
		document.all.aaa121.value = record.data.aaa121;	//业务类型
		document.all.dis_aab019.value = record.data.aab019_s;	//单位性质名称	
		document.all.aab019.value = record.data.aab019;	//单位性质
		document.all.dis_aab020.value = record.data.aab020_s;	//经济类型名称
		document.all.aab020.value = record.data.aab020;	//经济类型
		document.all.dis_aaa157.value = record.data.aaa157_s;	//基金款项名称
		document.all.aaa157.value = record.data.aaa157;	//基金款项
	}
	
	//新增
	function add(){
		odin.reset();
		document.all.ead174.value = "0";
	}
	
	//保存
	function save(){
		odin.submit(document.financeitemparaForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		var ead005 = document.all.ead005.value;
		document.all.ead174.value = "0";	//财务参数ID
		odin.setSelectValue('ead005', ead005);	//账套编码
		document.all.ead145.value = "";	//项目核算编码
		document.all.ead175.value = "";	//编码名称
		document.all.dis_aaa121.value = "";	//业务类型名称
		document.all.aaa121.value = "";	//业务类型
		document.all.dis_aab019.value = "";	//单位性质名称	
		document.all.aab019.value = "";	//单位性质
		document.all.dis_aab020.value = "";	//经济类型名称
		document.all.aab020.value = "";	//经济类型
		document.all.dis_aaa157.value = "";	//基金款项名称
		document.all.aaa157.value = "";	//基金款项
		getFinanceItemPara(ead005, getSucc, null);
	}
	
	function renderDigest(value, params, record, rowIndex, colIndex, ds){
		if(value==null || value ==''){
			value = '';
		}
    	return "<font color='#009933'><a style='text-decoration:none' href='javascript:void(0);' title='"+value+"'>"+value+"</a></font>";
	}

