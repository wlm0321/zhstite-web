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
	function doubleclick(){
		var grid = Ext.getCmp('ad27');
		var record = grid.getSelectionModel().getSelections()[0];
		document.all.dis_aaa121.value = record.data.aaa121_s;	//业务类型名称
		document.all.aaa121.value = record.data.aaa121;	//业务类型
		document.all.ead017.value = record.data.ead017;	//显示序号
		odin.setSelectValue('ead040', record.data.ead040);	//收支方式
		document.all.ead186.value = record.data.ead186;	//流水号
	}
	
	function get(){
		search(getSucc, null);
	}
	
	function getSucc(response){
		var ad27Store = Ext.getCmp('ad27').store;
		var ad27Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			ad27Data[i] = new Ext.data.Record({});
			ad27Data[i].data.ead186 = response.data[i].ead186
			ad27Data[i].data.aaa121_s = response.data[i].aaa121_s;	//业务类型名称
			ad27Data[i].data.aaa121 = response.data[i].aaa121;	//业务类型
			ad27Data[i].data.ead040 = response.data[i].ead040;	//收支方式
			ad27Data[i].data.ead017 = response.data[i].ead017;	//显示序号
		}
		ad27Store.removeAll();
		ad27Store.add(ad27Data);
	}
	
	function save(){
		odin.submit(businesspayparaForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		document.all.ead186.value = "0";
		search(getSucc, null);
	}
	
	function add(){
		odin.reset();
		document.all.ead186.value = "0";
	}

