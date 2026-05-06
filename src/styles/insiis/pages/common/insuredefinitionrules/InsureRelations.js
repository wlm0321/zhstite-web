	////////////保存险种关系//////////////
	function save()
	{
		odin.submit(document.InsureRelationsForm,saveSuccess,null);
	}
	function saveSuccess()
	{
		alert("保存成功");
		clear();
	}
	function add()
	{
		document.all.eaz125.value = '0';
	}
	/////////清屏////////////
	function clear()
	{
		document.all.eaz125.value = '0';
		odin.setSelectValue('eaz126','');	//险种类型一
		odin.setSelectValue('eaz127','');	//险种类型二
		odin.setSelectValue('eaz128','');	//险种关系
		
		document.all.delData.value='';
		records = new Array();
		del = new Array();
		m=0;
		getRelations();
	}
	
	//////////////////获取险种关系/////////////////
	function getRelations()
	{   
		var eac066  = document.all.eac066.value;
		getInsureRelations(eac066,getInsureRelationsSuccFun,null);
	}
	function getInsureRelationsSuccFun(response)
	{
		var ea32Store = Ext.getCmp('ea32').store;
		var ea32Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			ea32Data[i] = new Ext.data.Record({});
			ea32Data[i].data.eaz125 = response.data[i].eaz125;	//险种关系ID
			ea32Data[i].data.eaz126 = response.data[i].eaz126;	//险种一
			ea32Data[i].data.eaz127 = response.data[i].eaz127;	//险种二			
			ea32Data[i].data.eaz128 = response.data[i].eaz128;	//险种关系
			ea32Data[i].data.eac066 = response.data[i].eac066;	//参保身份
		}
		ea32Store.removeAll();
		ea32Store.add(ea32Data);
	}

/////////////////双击显示编辑///////////////
	function doubleclick(){
		var grid = Ext.getCmp('ea32');
		var record = grid.getSelectionModel().getSelections()[0];
		document.all.eaz125.value=record.data.eaz125;
		odin.setSelectValue('eaz126', record.data.eaz126);	//险种一
		odin.setSelectValue('eaz127', record.data.eaz127);	//险种二	
		odin.setSelectValue('eaz128', record.data.eaz128);	//险种关系
		odin.setSelectValue('eac066', record.data.eac066);	//参保身份
	}
	  /////////////////////减少一行////////////////////////////////////////
    function doCancel(){
			odin.confirm('是否删除选中行？',showResult2,'提示');
    }  
    var records = new Array();
	var del = new Array();
	var m=0;//用于纪录保存删除参数的标记
	showResult2 = function(btn){
		if(btn=="ok"){
    	var grid=Ext.getCmp('ea32').store;
    	var records = odin.ext.getCmp('ea32').getSelectionModel().getSelections();
	    del[m]=records[0].get('eaz125');
	    m=m+1;
	    document.all.delData.value=odin.encode(del);
	    var count = records.length;
	    for(var i=0;i<count;i++)
		    grid.remove(records[i]);
		}         
	}  	
	
	

