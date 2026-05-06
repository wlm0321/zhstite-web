	/*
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
	
	function openeac076(){
		var a = document.all.eac076.value;
		var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=EAC076&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		
		if(rs!=null){
			document.all.dis_eac076.value = rs.value;
			document.all.eac076.value = rs.key;
		}else{
			document.all.dis_eac076.value = '';
			document.all.eac076.value = '';
		}
	}
	
	function openeac077(){
		var a = document.all.eac077.value;
		var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=EAC077&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		
		if(rs!=null){
			document.all.dis_eac077.value = rs.value;
			document.all.eac077.value = rs.key;
		}else{
			document.all.dis_eac077.value = '';
			document.all.eac077.value = '';
		}
	}	

	function openeac078(){
		var a = document.all.eac078.value;
		var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=EAC078&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		
		if(rs!=null){
			document.all.dis_eac078.value = rs.value;
			document.all.eac078.value = rs.key;
		}else{
			document.all.dis_eac078.value = '';
			document.all.eac078.value = '';
		}
	}
	
	function openeac070(){
		var a = document.all.eac070.value;
		var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=EAC070&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		
		if(rs!=null){
			document.all.dis_eac070.value = rs.value;
			document.all.eac070.value = rs.key;
		}else{
			document.all.dis_eac070.value = '';
			document.all.eac070.value = '';
		}
	}

	function openaaa152(){
		var a = document.all.aaa152.value;
		var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=AAA152&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		
		if(rs!=null){
			document.all.dis_aaa152.value = rs.value;
			document.all.aaa152.value = rs.key;
		}else{
			document.all.dis_aaa152.value = '';
			document.all.aaa152.value = '';
		}
	}
*/
	function query()
	{
	    Ext.getCmp('mygroupbox').hide();
		var aae140 = document.all.aae140.value;
		if(aae140==''||aae140==null)
		{
			alert('请选择险种类型');
			return false;
		}
		getLedgPara();
	}
	
	//获取征缴规则参数
	function getLedgPara(){
		var aae140 = document.all.aae140.value;
		getLedgerPara(aae140, getSucc, null);	//根据险种获取征缴规则参数
	}
	
	function getSucc(response){
	    Ext.getCmp('mygroupbox').hide();
		var aa07Store = Ext.getCmp("aa07").store
		var aa07Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			aa07Data[i] = new Ext.data.Record({});
			aa07Data[i].data.aae140 = response.data[i].aae140;
			aa07Data[i].data.aaz112 = response.data[i].aaz112;
			aa07Data[i].data.aaa035 = response.data[i].aaa035;
			aa07Data[i].data.aaz289 = response.data[i].aaz289;
			aa07Data[i].data.aaa043 = response.data[i].aaa043;
			aa07Data[i].data.eaa043 = response.data[i].eaa043;
			aa07Data[i].data.aaa045 = response.data[i].aaa045;
			aa07Data[i].data.eaa042 = response.data[i].eaa042;
			aa07Data[i].data.aaa047 = response.data[i].aaa047;
			aa07Data[i].data.eaa044 = response.data[i].eaa044;
			aa07Data[i].data.aaa049 = response.data[i].aaa049;
			aa07Data[i].data.eaa045 = response.data[i].eaa045;
			aa07Data[i].data.aaa051 = response.data[i].aaa051;
			aa07Data[i].data.eaa046 = response.data[i].eaa046;
			aa07Data[i].data.aaa054 = response.data[i].aaa054;
			aa07Data[i].data.aaa055 = response.data[i].aaa055;
			aa07Data[i].data.aac004 = response.data[i].aac004;
			aa07Data[i].data.aae041 = response.data[i].aae041;
			aa07Data[i].data.aae042 = response.data[i].aae042;
			aa07Data[i].data.akc021 = response.data[i].akc021;
			aa07Data[i].data.eaa001 = response.data[i].eaa001;
			aa07Data[i].data.eaa002 = response.data[i].eaa002;
			aa07Data[i].data.eac076 = response.data[i].eac076;
			aa07Data[i].data.eac077 = response.data[i].eac077;
			aa07Data[i].data.eac078 = response.data[i].eac078;
			aa07Data[i].data.aab019 = response.data[i].aab019;
			aa07Data[i].data.eac070 = response.data[i].eac070;
			aa07Data[i].data.aaa152 = response.data[i].aaa152;
			aa07Data[i].data.aae100 = response.data[i].aae100;
		}
		aa07Store.removeAll();
  		aa07Store.add(aa07Data);
	}
	//双击显示
	function doubleclick(){
	    Ext.getCmp('mygroupbox').hide();
		var grid = Ext.getCmp('aa07');
		var record = grid.getSelectionModel().getSelections()[0];
		odin.setSelectValue('aae140', record.data.aae140);//险种类型
		filterAaz289();
		document.all.aaz112.value = record.data.aaz112;	//分账ID
		document.all.aaa035.value = record.data.aaa035;	//分账规则名称
		odin.setSelectValue('aaz289', record.data.aaz289);	//征缴规则参数
		document.all.aaa043.value = record.data.aaa043;	//单位缴纳划账比例
		document.all.eaa043.value = record.data.eaa043;	//单位缴纳划账金额
		document.all.aaa045.value = record.data.aaa045;	//个人缴纳划账比例
		document.all.eaa042.value = record.data.eaa042;	//个人缴纳划账金额
		document.all.aaa047.value = record.data.aaa047;	//财政拨入账户比例
		document.all.eaa044.value = record.data.eaa044;	//财政拨入账户金额
		document.all.aaa049.value = record.data.aaa049;	//其他来源一划账户比例	
		document.all.eaa045.value = record.data.eaa045;	//其他来源一划账户金额
		document.all.aaa051.value = record.data.aaa051;	//其他来源二划账户比例	
		document.all.eaa046.value = record.data.eaa046;	//其他来源二划账户金额
		document.all.aaa054.value = record.data.aaa054;	//开始年龄(工龄)	
		document.all.aaa055.value = record.data.aaa055;	//截止年龄(工龄)	
		odin.setSelectValue('aac004', record.data.aac004);	//性别	
		document.all.aae041.value = record.data.aae041;	//开始年月	
		document.all.aae042.value = record.data.aae042;	//开始年月		
		document.all.eaa001.value = record.data.eaa001;	//医保缴费年限下限
		document.all.eaa002.value = record.data.eaa002;	//医保缴费年限上限
		odin.setSelectValue('eac076', record.data.eac076);	//特殊人员类别
		odin.setSelectValue('eac077', record.data.eac077);	//二乙标记
		odin.setSelectValue('eac078', record.data.eac078);	//建国前老工人标记
		odin.setSelectValue('aab019', record.data.aab019);  //单位性质
		odin.setSelectValue('eac070', record.data.eac070);  //待遇享受状态
		odin.setSelectValue('aaa152', record.data.aaa152);  //军转级别
		odin.setSelectValue('akc021', record.data.akc021);  //医疗人员类别
		odin.setSelectValue('aae100', record.data.aae100);	//当前有效标志
		
	}
	function add(){
		document.all.aaz112.value = "0";
		save();
	}
	
	function save(){
		//if(checkDate()!=false)
		var aaz112 = document.all.aaz112.value;
		if(aaz112==''||aaz112==null)
		{
			alert('如果是新增规则，请点击"新增"；否则请选择一条规则修改后再点保存');
			return false;
		}
		odin.submit(document.LedgerParaForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
	    Ext.getCmp('mygroupbox').hide();
		clear();
	}
	
	///////////检验分账规则开始年月////////////
	function checkAae041()
	{
		var aae041=document.all.aae041.value;
		aae041 = aae041.replace(/\s|\-/g, "");//去掉所有空格及"-"
		if(aae041!=""&&aae041!=null)
		{
			 if(aae041.length<6)
			 {
	          alert("开始年月格式不对，手动输时正确的格式为『198410』！");
	          document.all.aae041.value="";
			  document.all.aae041.focus();
	          return false;
			 }
		}
	     document.all.aae041.value = aae041;
		checkAae042();
	}
	///////////检验分账规则结束年月////////////
	function checkAae042()
	{
		var aae041=document.all.aae041.value;
		if(aae041==""||aae041==null)
		{
			alert("先输入开始年月");
			document.all.aae042.value='';
			document.all.aae041.focus();
			return false;
		}
		var aae042=document.all.aae042.value;
        aae042 = aae042.replace(/\s|\-/g, "");//去掉所有空格及"-"
		if(aae042!=""&&aae042!=null)
		{
			if(aae042.length<6)
			{
	            alert("开始年月格式不对，手动输时正确的格式为『198410』！");
	            document.all.aae042.value="";
				document.all.aae042.focus();
	            return false;
			 }
			if((aae041-aae042>0)==true)
			{
				alert("结束年月不能小于开始年月");
	            document.all.aae042.value="";
				document.all.aae042.focus();
				return false;
			}
	     document.all.aae042.value=aae042;
		}
		//checkDate();
	}
	//////////检验起止年月和已有同种规则是否冲突
	function checkDate()
	{
		var aaz112 = document.all.aaz112.value;
		var aae140 = document.all.aae140.value;
		var aaa035 = document.all.aaa035.value;//规则名称
		var aac004 = document.all.aac004.value;//性别
		var akc021 = document.all.akc021.value;//医疗人员类别
		var eac076 = document.all.eac076.value;//特别人员类别
		var eac077 = document.all.eac077.value;//二乙标记串
		var eac078 = document.all.eac078.value;//建国老工人标记
		var aab019 = document.all.aab019.value;//单位性质
		var eac070 = document.all.eac070.value;//待遇享受状态
		var aaa152 = document.all.aaa152.value;//军转级别
		var aae041 = document.all.aae041.value;
		var aae042 = document.all.aae042.value;
		var aae100 = document.all.aae100.value;
		var data = odin.ext.getCmp('aa07').store.data;
		for(var i=0;i<data.length;i++)
		{
			if(data.itemAt(i).get('aaz112')!=aaz112&&data.itemAt(i).get('aae100')=='1'&&
			   data.itemAt(i).get('aac004')==aac004&&data.itemAt(i).get('akc021')==akc021&&
			   data.itemAt(i).get('eac076')==eac076&&data.itemAt(i).get('eac077')==eac077&&
			   data.itemAt(i).get('eac078')==eac078&&data.itemAt(i).get('aab019')==aab019&&
			   data.itemAt(i).get('eac070')==eac070&&data.itemAt(i).get('aaa152')==aaa152&&
			   data.itemAt(i).get('aae140')==aae140&&data.itemAt(i).get('aae100')==aae100)
			{
				if((aae041-data.itemAt(i).get('aae041')<=0&&aae042-data.itemAt(i).get('aae041')>0)&&
				   (aae041-data.itemAt(i).get('aae041')>=0&&aae041-data.itemAt(i).get('aae041')<=0))
				{
					odin.setSelectValue('aae140_', data.itemAt(i).get('aae140'));//险种类型
					document.all.aaa035_.value=data.itemAt(i).get('aaa035');
					document.all.aae041_.value=data.itemAt(i).get('aae041');
					document.all.aae042_.value=data.itemAt(i).get('aae042');
	   				Ext.getCmp('mygroupbox').show();
				   	alert('要保存的规则和已有规则的起止年月有交集，具体请看"起止年月有交集的已有规则"');
				   	return false;
				}
			}
		}
	}
	/////判断分账规则名是否重复
	function checkAaa035()
	{
		var aaz112 = document.all.aaz112.value;
		var aae140 = document.all.aae140.value;
		var ezd001 = document.all.ezd001.value;
		var aaz289 = document.all.aaz289.value;
		var aaa035 = document.all.aaa035.value;
		var data = odin.ext.getCmp('aa07').store.data;
		for(var i=0;i<data.length;i++)
		{
			if(data.itemAt(i).get('aaa035')==aaa035&&data.itemAt(i).get('aaz112')!=aaz112&&
				data.itemAt(i).get('aae140')==aae140&&date.itemAt(i).get('ezd001')==ezd001&&
				data.itemAt(i).get('aaz289')==aaz289)
			{
				alert('分账规则名已存在，请重新输入');
				document.all.aaa035.value='';
				return false;
			}
		}
	}
	/*
	function renderDigest(value, params, record, rowIndex, colIndex, ds){
		if(value==null || value ==''){
			value = '';
		}
    	return "<font color='#009933'><a style='text-decoration:none' href='javascript:void(0);' title='"+value+"'>"+value+"</a></font>";
	}
	* */
	//根据险种过滤征缴规则参数
	function filterAaz289(){
		var aae140 = document.all.aae140.value;
		odin.setSelectValue('aaz289', null);
		clearAaz289();
		odin.loadDataForSelectStore('aaz289','AAZ289',aae140,null);
		clear();
	}
	function clearAaz289()
	{
		var store = odin.ext.getCmp("aaz289_combo").store;
   		var count = store.getCount();
		for(i=0;i<count;i++)
		{
			store.remove(store.getAt(0));
		}
	}
	function clear()
	{
		document.all.aaz112.value = 0;	//分账ID
		document.all.aaa035.value = '';	//分账规则名称
		odin.setSelectValue('aaz289', '');	//征缴规则参数
		document.all.aaa043.value = 0;	//单位缴纳划账比例
		document.all.eaa043.value = 0;	//单位缴纳划账金额
		document.all.aaa045.value = 0;	//个人缴纳划账比例
		document.all.eaa042.value = 0;	//个人缴纳划账金额
		document.all.aaa047.value = 0;	//财政拨入账户比例
		document.all.eaa044.value = 0;	//财政拨入账户金额
		document.all.aaa049.value = 0;	//其他来源一划账户比例	
		document.all.eaa045.value = 0;	//其他来源一划账户金额
		document.all.aaa051.value = 0;	//其他来源二划账户比例	
		document.all.eaa046.value = 0;	//其他来源二划账户金额
		document.all.aaa054.value = '';	//开始年龄(工龄)	
		document.all.aaa055.value = '';	//截止年龄(工龄)	
		odin.setSelectValue('aac004', '');	//性别	
		document.all.aae041.value = '';	//开始年月	
		document.all.aae042.value = '';	//开始年月		
		document.all.eaa001.value = '';	//医保缴费年限下限
		document.all.eaa002.value = '';	//医保缴费年限上限
		odin.setSelectValue('eac076', '');	//特殊人员类别
		odin.setSelectValue('eac077', '');	//二乙标记
		odin.setSelectValue('eac078', '');	//建国前老工人标记
		odin.setSelectValue('aab019', '');  //单位性质
		odin.setSelectValue('eac070', '');  //待遇享受状态
		odin.setSelectValue('aaa152', '');  //军转级别
		odin.setSelectValue('akc021', '');  //医疗人员类别
		odin.setSelectValue('aae100', '1');	//当前有效标志
		
		getLedgPara();
		
	}
	
	
	

