var aac001;
var ame001;//已支付生育医疗费（机构的）
var amc024;//生育医疗类别
var amc026;//生育津贴类型
var eaa023;//上年度缴费基数
var eae010;//完整的生育医疗费
var amc028;//胎儿数
var aae030;//门诊发生时间（年月）
var aaz308;//人员医疗结算事件ID
function doEkc005(response){
	qkEkc005();
	aac001=response.aac001;
	document.all.aac001.value=aac001;
	document.all.aac003.value=response.aac003;
	//alert("aaa:"+aac003);
	if(aac001!=null&&aac001!=""){
		//alert("aac001:"+aac001);
		var sql="select b.ekc005,b.akc196 as amc024,c.amc026 "+
		//(select aaa103 from v_aa10 where aaa100='AMC024' and aaa102=b.akc196) as amc024,(select aaa103 from v_aa10 where aaa100='AMC026' and aaa102=c.amc026) as amc026
		",to_number(substr(to_char(a.aae030),0,6)) as aae030,b.amc028,a.ame001,a.aaz308 "+
		"from kc25_sy a,kc29 b,mc08 c where a.aae140=40 and a.ekz025='1' and a.aaz217=b.aaz217 and a.aaz216=c.aaz217 and c.aka130=51 and c.aae100=1 and a.aac001='"+aac001+"' and rownum <= 1 order by a.aaz308 desc";
		//and a.ekz025='1'//状态为登账（测试时去除）
		//alert("sql:"+sql);
		query0(sql,query0Success,null);
	}else{}
}
function query0Success(response){
	document.all.ekc005.value=response.data[0][0];
	amc024=response.data[0][1];
	document.all.amc024.value=amc024;
	amc026 = response.data[0][2];
	aae030 = response.data[0][3];
	amc028 = response.data[0][4];
	ame001 = response.data[0][5];
	aaz308 = response.data[0][6];
	document.all.ame001.value=ame001;
	document.all.aaz308.value=aaz308;
	//alert("amc028:"+amc028);
	if(amc026=='0109'){
		document.all.amc026.value="妊娠4个月以下流产或者子宫外怀孕";
		odin.setSelectValue("sfyjt","1");
		//document.all.sfyjt.disabled=true;
		//document.all.sfyjt.disabled=false;//对下拉框无效
	}else if(amc026=='0110'){
		document.all.amc026.value="妊娠4个月以上流产或者子宫外怀孕";
		odin.setSelectValue("sfyjt","1");
	}else if(amc026=='0111'){
		document.all.amc026.value="补发（无待遇）";
		odin.setSelectValue("sfyjt","0");
		odin.setComboReadOnly("sfyjt",true);//下拉框设置只读，确实有效，但界面效果不理想
	}else{
		document.all.amc026.value=amc026+"（无待遇）";
		odin.setSelectValue("sfyjt","0");
		odin.setComboReadOnly("sfyjt",true);//下拉框设置只读，确实有效，但界面效果不理想
	}
	doSfyjt();
	//odin.setSelectValue("ekc005",response.data[0][0]);
	//odin.setSelectValue("amc024",response.data[0][1]);
	//odin.setSelectValue("amc026",response.data[0][2]);
	doEac044();
}
function qkEkc005(){
	document.all.aac001.value="";
	document.all.ekc005.value="";
	document.all.amc024.value="";
	document.all.amc026.value="";
	document.all.emc001.value="0.00";
	document.all.eac044.value="0.00";
	document.all.eac045.value="0.00";
	document.all.eac046.value="0.00";
	aac001=null;
	//odin.setComboReadOnly("sfyjt",false);//更改后onchange失效
	//alert("已清空！");
}
function doEac046(){
	var eac044 = document.all.eac044.value;
	var eac045 = document.all.eac045.value;
	var eac046 = Number(eac044)+Number(eac045);
	//alert('doeac046:'+eac046);
	document.all.eac046.value=eac046
}

function doSfyjt(){
	if(aac001!=null&&aac001!=""){
		var sfyjt = document.all.sfyjt.value;
		//alert('sfyjt:'+sfyjt);
		if(sfyjt==1){
			//方法一：开放输入框给业务填写
			//document.all.emc001.disabled=false;
			//document.all.eac045.disabled=false;
			//方法二：根据津贴类型和门诊发生时间获取缴费基数和生育津贴
			//alert('aac001:'+aac001+";门诊发生时间aae030:"+aae030+";津贴类型amc026:"+amc026);
			var sql="select a.eaa023,a.eaa021 from Ma02 a where a.aaz001=(select aaz001 from ac20 where aac001 ='"+aac001+"' and aae140=40 and aac031=1) "+
				"and a.eaa021 = (select max(b.eaa021) from Ma02 b where b.aaz001=(select aaz001 from ac20 where aac001 ='"+aac001+"' and aae140=40 and aac031=1) "+
				"and b.eaa021 <='"+aae030+"')";
			//alert("sql:::"+sql);
			query0(sql,query1Success,null);
		}else{
			document.all.emc001.value="0.00";
			document.all.eac045.value="0.00";
			document.all.emc001.disabled=true;
			document.all.eac045.disabled=true;
			doEac046();
		}
	}else{
		alert('请先选择人员！');
	}
}
function query1Success(response){
	eaa023 = response.data[0][0];
	//alert("缴费基数eaa023:"+eaa023);
	var sql="select eae010,aaa036 from Ma01 where amc026='"+amc026+"' and (amc028='"+amc028+"' or amc028 is null) and aae041<='"+aae030+"' and ('"+aae030+"'<=aae042 or aae042 is null)";
	query0(sql,query2Success,null);
}
function query2Success(response){
	var eae010_1 = response.data[0][0];//待遇系数
	//alert("待遇系数eae010_1:"+eae010_1);
	//在query1Success和query2Success中给eaa023和eae010_1赋值，然后计算
	if(eaa023!=null&&eaa023!=""&&eae010_1!=null&&eae010_1!=""){
		var emc001=Math.round(eaa023*10)/10;
		var eac045=Math.round(eaa023*eae010_1*10)/10;
		document.all.emc001.value=emc001;
		document.all.eac045.value=eac045;
		doEac046();
	}else{
		alert("信息不完整！计算生育津贴失败！");
	}
}
function doEac044(){
	if(amc024!=null&&amc024!=""&&amc024!="null"){
		var sql="select eae010,aaa036 from Ma01 where amc026 ='"+amc024+"' and aae041<='"+aae030+"' and ('"+aae030+"'<=aae042 or aae042 is null)";
		//alert("sql:"+sql);
		query0(sql,query3Success,null);
	}else{
		alert("未获取到生育医疗类别！");
	}
}
function query3Success(response){
	eae010 = response.data[0][0];//完整的生育医疗费
	//alert("eae010:"+eae010);
	document.all.eae010.value=eae010;
	if(eae010!=null&&ame001!=null){
		var eac044=Number(eae010)-Number(ame001);
		if(eac044>0){
			document.all.eac044.value=eac044;
			doEac046();
		}
	}
}
function save(){
	//var amc024 = document.all.amc024.value;
	//var amc026 = document.all.amc026.value;
	if(amc024!=null&&amc024!=""&&amc026!=null&&amc024!=""&&aaz308!=null&&aaz308!=""){
		var aae002 = document.all.aae002.value;
		var emc001 = document.all.emc001.value;
		var eac044 = document.all.eac044.value;
		var eac045 = document.all.eac045.value;
		var eac046 = document.all.eac046.value;
		if(aae002!=null&&aae002!=""&&emc001!=null&&emc001!=""&&eac044!=null&&eac044!=""&&eac045!=null&&eac045!=""&&eac046!=null&&eac046!=""){
			//提交
			//save2(aaz308,aae002,emc001,eac044,eac045,eac046,saveSuccess,null);
			odin.submit(document.BenefitMonthlyForm3,saveSuccess,null);
		}else{
			alert("信息不完整！");
		}
	}else{
		alert("未获取到已登账的生育津贴信息！");
	}
}

function saveSuccess(){
	alert("计算成功");
	qkEkc005();
}

