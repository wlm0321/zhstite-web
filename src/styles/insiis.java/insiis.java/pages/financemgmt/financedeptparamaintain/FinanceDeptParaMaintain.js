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
	
	function openeab009(){
		var a = document.all.eab009.value;
		var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=EAB009&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		
		if(rs!=null){
			document.all.dis_eab009.value = rs.value;
			document.all.eab009.value = rs.key;
		}else{
			document.all.dis_eab009.value = '';
			document.all.eab009.value = '';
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

	//获取财务部门核算规则参数信息
	function get(){
		var ead005 = document.all.ead005.value;
		getFinanceDeptPara(ead005, getSucc, null);	//根据账套编码获取财务部门核算规则参数信息
	}
	
	function getSucc(response){
		var ad24Store = Ext.getCmp('ad24').store;
		var ad24Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			ad24Data[i] = new Ext.data.Record({});
			ad24Data[i].data.ead174 = response.data[i].ead174;	//财务参数ID
			ad24Data[i].data.ead005 = response.data[i].ead005;	//账套编码
			ad24Data[i].data.ead146 = response.data[i].ead146;	//部门核算编码
			ad24Data[i].data.ead175 = response.data[i].ead175;	//编码名称
			ad24Data[i].data.aaa121_s = response.data[i].aaa121_s;	//业务类型名称
			ad24Data[i].data.aaa121 = response.data[i].aaa121;	//业务类型
			ad24Data[i].data.aab019_s = response.data[i].aab019_s;	//单位性质名称	
			ad24Data[i].data.aab019 = response.data[i].aab019;	//单位性质
			ad24Data[i].data.aab020_s = response.data[i].aab020_s;	//经济类型名称
			ad24Data[i].data.aab020 = response.data[i].aab020;	//经济类型
			ad24Data[i].data.eab009_s = response.data[i].eab009_s;	//所属乡镇名称
			ad24Data[i].data.eab009 = response.data[i].eab009;	//所属乡镇
			ad24Data[i].data.aaa157_s = response.data[i].aaa157_s;	//基金款项名称
			ad24Data[i].data.aaa157 = response.data[i].aaa157;	//基金款项
		}
		ad24Store.removeAll();
		ad24Store.add(ad24Data);
	}
	//双击显示编辑
	function doubleclick(){
		var grid = Ext.getCmp('ad24');
		var record = grid.getSelectionModel().getSelections()[0];
		document.all.ead174.value = record.data.ead174;	//财务参数ID
		odin.setSelectValue('ead005', record.data.ead005);	//账套编码
		document.all.ead146.value = record.data.ead146;	//部门核算编码
		document.all.ead175.value = record.data.ead175;	//编码名称
		document.all.dis_aaa121.value = record.data.aaa121_s;	//业务类型名称
		document.all.aaa121.value = record.data.aaa121;	//业务类型
		document.all.dis_aab019.value = record.data.aab019_s;	//单位性质名称	
		document.all.aab019.value = record.data.aab019;	//单位性质
		document.all.dis_aab020.value = record.data.aab020_s;	//经济类型名称
		document.all.aab020.value = record.data.aab020;	//经济类型
		document.all.dis_eab009.value = record.data.eab009_s;	//所属乡镇名称
		document.all.eab009.value = record.data.eab009;	//所属乡镇
		document.all.dis_aaa157.value = record.data.aaa157_s;	//基金款项名称
		document.all.aaa157.value = record.data.aaa157;	//基金款项
	}
	//增加
	function add(){
		odin.reset();
		document.all.ead174.value = "0";
	}
	//保存
	function save(){
		odin.submit(document.financedeptparaForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		var ead005 = document.all.ead005.value;
		document.all.ead174.value = "0";	//财务参数ID
		odin.setSelectValue('ead005', ead005);	//账套编码
		document.all.ead146.value = "";	//部门核算编码
		document.all.ead175.value = "";	//编码名称
		document.all.dis_aaa121.value = "";	//业务类型名称
		document.all.aaa121.value = "";	//业务类型
		document.all.dis_aab019.value = "";	//单位性质名称	
		document.all.aab019.value = "";	//单位性质
		document.all.dis_aab020.value = "";	//经济类型名称
		document.all.aab020.value = "";	//经济类型
		document.all.dis_eab009.value = "";	//所属乡镇名称
		document.all.eab009.value = "";	//所属乡镇
		document.all.dis_aaa157.value = "";	//基金款项名称
		document.all.aaa157.value = "";	//基金款项
		getFinanceDeptPara(ead005, getSucc, null);
	}

