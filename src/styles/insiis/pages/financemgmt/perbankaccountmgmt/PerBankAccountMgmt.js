	function getPerInfo(response){
		document.all.aac001_h.value = response.aac001;
		document.all.aac003.value = response.aac003;
		odin.setSelectValue('aac004', response.aac004);
		document.all.aae135.value = response.aae135;
		search(response.aac001, searchSucc, null);
		var ac11Store = Ext.getCmp("ac11").store;
		ac11Store.removeAll();
	}
	
	function searchSucc(response){
		var ac11Store = Ext.getCmp("ac11").store;
		if(response.data == null || response.data ==""){
			showResult("ok");
		}else{
			var ac11Data = new Array(response.data.length);
			for(var i = 0; i < response.data.length; i++){
				ac11Data[i] = new Ext.data.Record({});
				ac11Data[i].data.aaz304 = response.data[i].aaz304;
				ac11Data[i].data.aac001 = response.data[i].aac001;
				ac11Data[i].data.aae009 = response.data[i].aae009;
				ac11Data[i].data.aae010 = response.data[i].aae010;
				ac11Data[i].data.aae008 = response.data[i].aae008;
				ac11Data[i].data.aaa082 = response.data[i].aaa082;
			}
			ac11Store.removeAll();
			ac11Store.add(ac11Data);		
		}

	}
	
	function add(){
		odin.confirm('是否增加一行',showResult,'提示');
	}
	
	function showResult(btn){
		if(btn == "ok"){
			//增加一行
			var ac11Data = Ext.getCmp("ac11").store.data;
			if(ac11Data.length == 0){
				var aac001 = document.all.aac001_h.value;
				var aac003 = document.all.aac003.value;
				odin.addGridRowData('ac11',{aaz304:0,aac001:aac001,aae009:aac003,aae010:"",aae008:"",aaa082:""});
			}
			else{
				alert("已有账号不可增加");
			}
		}
	}
	
	function save(){
		odin.ext.getCmp('ac11').stopEditing();
		odin.getGridJsonData("ac11");
		odin.submit(document.perbankaccountForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		odin.reset();
	}
	function clear(){}
	function compute(){}
	function query(){}

