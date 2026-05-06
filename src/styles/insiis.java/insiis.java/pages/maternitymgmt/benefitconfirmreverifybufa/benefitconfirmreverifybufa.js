	function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.akb020.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044); 
	}	
}
	var aaa=0;
	function doSelect(record){
		document.all.aac001.value=record.aac001;
		document.all.aac003.value=record.aac003;
		document.all.aae135.value=record.aae135;
		var date=new Date();
		var month=date.getMonth()+1;
		var day=date.getDate();
		var begin;
		var end;
		if(day>26){
			var t=month;
			month+="";
			if(month.length<2){
				month="0"+month;
			}
			begin=date.getYear()+""+month+"27";
			t=(t+1)+"";
			if(t.length<2){
				t="0"+t;
			}
			end =date.getYear()+""+t+"26";
		}else{
			var t=month;
			month=(month-1)+"";
			if(month.length<2){
				month="0"+month;
			}
			begin=date.getYear()+""+month+"27";
			t=t+"";
			if(t.length<2){
				t="0"+t;
			}
			end =date.getYear()+""+t+"26";
		}
		if(month.length<2){
			month="0"+month;
		}
		var aae002=date.getYear()+""+month;
		var sql="select mc02.*,ab01.aab001,ab01.aab019,ae10.aab004 from mc02 mc02,ab01 ab01,ae10 ae10 where to_char(mc02.amc020,'yyyymmdd')>20160100 and mc02.aaz001=ab01.aaz001 and mc02.aaz001=ae10.aaz001";
		sql+=" and exists( select * from sbds_userlog where functionid='4028c7a416c2efdb0116c2f1d1a00003'";
		sql+=" and to_char(aae036,'yyyymmdd')between 20160100 and 20180302 and aac001=mc02.aac001 ) ";
		sql+=" and not exists( select * from sbds_userlog where functionid in('4028c7a416c2efdb0116c2f1d1a00003','300b7ead3c101ce067c7e7984a8f674d') ";
		sql+=" and aac001=mc02.aac001 and to_char(aae036, 'yyyymmdd') between "+begin+" and "+ end + " and eae024='0' ) ";
		sql+=" and not exists( select * from ac10 where aac001=mc02.aac001 and aac155='MC02PR' and aac156=mc02.aaz308)";
		sql+=" and mc02.aac001="+record.aac001;
		sql+=" and exists(select * from ac73 where aaa036='400001' and aaz308=mc02.aaz308) and mc02.amc026 <>'0111'"
//		odin.alert(sql);
		odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});
		cxdy();
	}
	function setbenefitList(aaz308){
		
		var sql="select ac73.*,aa17.aaa037 from ac73 ac73,aa17 aa17 where aa17.aaa036=ac73.aaa036 and aaz308="+aaz308;		
//		odin.alert(sql);
		odin.loadPageGridWithQueryParams("benefitList",{querySQL:sql,sqlType:"SQL"});
	}
	function doChange(e){
		var grid = e.grid;
	    var value = e.value;
	    var row = e.row;
	    var column = e.column;
	    var rowData = grid.store.getAt(row);
	   if((rowData.get('aaa036')!='400002') && (rowData.get('aaa036')!='400004')){
	     e.cancel = true;
	   }else{
	   e.cancel =false;
	   }
	}
	function doChange1(e){
		var grid = e.grid;
	    var value = e.value;
	    var field = e.field;
	    var row = e.row;
	    var column = e.column;
	    var rowData = grid.store.getAt(row);
	     if(rowData.get('benefit')>rowData.get('benefit2')){
	    	field='benefit';
	    	grid.store.getAt(row).set(field,rowData.get('benefit2'));
	    }
	    var benefitListStore=Ext.getCmp("benefitList2").store;
	    var eac046 = 0;
	    if(document.all.aaz313.value=='1'){
	     for(var i=0;i<benefitListStore.data.length;i++){
	     	if(benefitListStore.data.itemAt(i).get('aaa036')=='400002'||benefitListStore.data.itemAt(i).get('aaa036')=='400004'){
	     	  var ben=benefitListStore.data.itemAt(i).get('benefit');
	    	  eac046=Math.round(parseFloat(eac046)*100)/100+Math.round(parseFloat(ben)*100)/100;
	     	}
	     
	     }
	    }else{
	     for(var i=0;i<benefitListStore.data.length;i++){
	    	var ben=benefitListStore.data.itemAt(i).get('benefit');
	    	eac046=Math.round(parseFloat(eac046)*100)/100+Math.round(parseFloat(ben)*100)/100;
	     }
	    }
	    document.all.eac046.value=odin.round(eac046,2);
	}
	function save(){
		var aae145=document.all.aae145.value;
		
		if(aae145=='21'){
			if(!document.all.aae133.value){
				alert("领取人姓名不为空");
				return;
			}
			if(!document.all.eae021.value){
				alert("与参保人关系不为空");
				return;
			}
			if(!document.all.aae136.value){
				alert("证件号码不为空");
				return;
			}
			if(!document.all.aae010.value){
				alert("银行帐号不为空");
				return;
			}
			if(!document.all.aae010.value){
				alert("开户银行不为空");
				return;
			}
			if(!document.all.aae009.value){
				alert("开户名不为空");
				return;
			}
			}	
		if(document.all.eac046.value<=0){
				alert("本次补发金额为零或小于零不能办理");
				return;
			}
		var gridItemStore=Ext.getCmp("benefitList2").store;
		var saveData=new Array();
		var j=0;
		var rizhi="";
		for(var i=0;i<gridItemStore.data.length;i++){
			if(true){	
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];					
				}
				j++;
			}}

		var store = Ext.util.JSON.encode(saveData);//把数组打包成json
 		document.all.grid2Data.value=store;
    	if(saveData==""){
    		alert("该人没有需要补发的项目");
    	}

		odin.submit(BenefitConfirmBuFaForm,saveSucc,saveFild);
	}
	function saveSucc(response){
		alert("保存成功");
		odin.alert("生育待遇核定成功",other);
		var aaz002 = response.data;
		document.all.aaz002.value=aaz002;
	}
	
	function other(){
	var aae145 = document.all.aae145.value;
	var aaz002=document.all.aaz002.value;
	if(aae145 == "21"){	//社保直接发放
  	if(confirm("是否打印生育保险待遇拨付单？")){
  			odin.billPrint("JX02010024","","YWRZID "+aaz002,true);
  		}	
	}
  		odin.reset();
  }
	function saveFild(){
		alert("保存失败");
	}
	function calBenefit(){
		if(aaa==1){
			return ;
		}
		aaa+=1;
		var ccc=new Ext.data.Record({});
		ccc.data.aaa036='400001';
		ccc.data.aaa036Name="生育津贴";
		ccc.data.benefit=document.all.emc001.value;
		ccc.data.benefit2=document.all.emc001.value;
		document.all.eac046.value=document.all.emc001.value
		Ext.getCmp("benefitList2").store.add(ccc);
	}
	function getBankAccount()
		{
			odin.confirm("确定将报销费用发给个人账号？",doOther,"提示");	
			
		}
		function doOther()
		{
			var aae136=document.all.aae136.value;
			if(aae136==''||aae136==null)
			{
				alert("请先确定领取人身份证！");
				return;
			}
			else
			{
				//获取绑定银行账号
				getBankAcc(aae136,getBankAccSucc,null);
			}
			
		}
	function getBankAccSucc(response)
	{
		if(response.data.aae008==''||response.data.aae010==null)
		{
			alert("无绑定账号!");
		}
		else
		{
			odin.setSelectValue('aae008',response.data.aae008);
			document.all.aae010.value=response.data.aae010;
			document.all.aae009.value=response.data.aae009;
			document.all.eaz049.value=response.data.eaz049;
		}
	}
	function cxdy(){
		document.getElementById("div1").style.display="";
		document.getElementById("div3").style.display="";
	}
	function quxiao(){
		document.getElementById("div1").style.display="none";
		document.getElementById("div3").style.display="none";
	}
	function queding(){
		var gridItemStore=Ext.getCmp("grid1").store;
		var flag=0;
		for(var i=0;i<gridItemStore.data.length;i++){	
			var aa=gridItemStore.data.itemAt(i);
				if(aa.get('check')==true){
					flag+=1;
					if(flag>1){
						alert("一次只能选一条信息");
						return ;
					}
					if(aa.get('aaz313')=='1'){
						alert("该人员是预算内人员不能补发");
						odin.reset() ;
					}
					odin.setSelectValue('aab019',aa.get('aab019'));
					odin.setSelectValue('amc026','0111');
					odin.setSelectValue('amc024',aa.get('amc024'));
					odin.setSelectValue('amc030',aa.get('amc030'));
					odin.setSelectValue('aaz313',aa.get('aaz313'));
					odin.setSelectValue('amc031',aa.get('amc031'));
					//odin.setSelectValue('akb020',aa.get('akb020'));
					document.all.akb020.value=aa.get('akb020');
					odin.setSelectValue('aae044',aa.get('akb020'));
					
					odin.setSelectValue('amc027',aa.get('amc027'));
					odin.setSelectValue('eac080',aa.get('eac080'));
					if(aa.get('aab001')!=null&&aa.get('aab001')!='')
					document.all.aab001.value=aa.get('aab001');
					if(aa.get('aaz308')!=null&&aa.get('aaz308')!='')
					document.all.aaz308.value=aa.get('aaz308');
					if(aa.get('aab004')!=null&&aa.get('aab004')!='')
					document.all.aab004.value=aa.get('aab004');
					if(aa.get('amc020')!=null&&aa.get('amc020')!='')
					document.all.amc020.value=aa.get('amc020').split(" ")[0];
					if(aa.get('amc028')!=null&&aa.get('amc028')!='')
					document.all.amc028.value=aa.get('amc028');
					if(aa.get('amc021')!=null&&aa.get('amc021')!='')
					document.all.amc021.value=aa.get('amc021');
					if(aa.get('emc002')!=null&&aa.get('emc002')!='')
					document.all.emc002.value=aa.get('emc002');
					if(aa.get('emc003')!=null&&aa.get('emc003')!='')
					document.all.emc003.value=aa.get('emc003');
					if(aa.get('amc022')!=null&&aa.get('amc022')!='')
					document.all.amc022.value=aa.get('amc022');
					if(aa.get('emc001')!=null&&aa.get('emc001')!='')
					document.all.emc001.value=aa.get('emc001');
					if(aa.get('eac079')!=null&&aa.get('eac079')!='')
					document.all.eac079.value=aa.get('eac079');
					if(aa.get('eac082')!=null&&aa.get('eac082')!='')
					document.all.eac082.value=aa.get('eac082');
					if(aa.get('eac081')!=null&&aa.get('eac081')!='')
					document.all.eac081.value=aa.get('eac081');
					if(aa.get('eac046')!=null&&aa.get('eac046')!='')
					document.all.eac046s.value=aa.get('eac046');
					if(aa.get('aaz001')!=null&&aa.get('aaz001')!='')
					document.all.aaz001.value=aa.get('aaz001');	
					if(aa.get('aaz159')!=null&&aa.get('aaz159')!='')
					document.all.aaz159.value=aa.get('aaz159');	
					setbenefitList(aa.get('aaz308'));			
				}				
				}
				
		quxiao();
		odin.setSelectValue("eae021","01");
		eae021Change();
	}
	
	
	function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "31"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "21"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display="";
			var aaz001 = document.all.aaz001.value;
			if(aaz001 == null || aaz001 == ""){
	    		return;
	    	}
			getBankAccountInfo(aaz001,getInfoSucc,null);  
		}
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "12"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
}
	function clearAll(){
		document.all.eac014.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";
		document.all.aae133.value = "";
		document.all.aae136.value = "";
		document.all.aae010.value = "";
		document.all.aae009.value = "";
		document.all.eaz049.value = "";
		odin.setSelectValue("aae008",""); 
		odin.setSelectValue("eae021",""); 
	}
	
	function getInfoSucc(response){
		document.all.aae010.value = response.data.aae010;
		document.all.aae009.value = response.data.aae009;
		document.all.eaz049.value = response.data.eaz049;
		document.all.aae136.value= document.all.aae135.value;
		document.all.aae133.value= document.all.aac003.value;
		odin.setSelectValue('eae021','01');
		aae010Change();
	}
	function aae010Change(){
		var aae010 = document.all.aae010.value;
		var eaz049 = document.all.eaz049.value;
		var aae009 = document.all.aae009.value;
		if(aae010==null || aae010=="" || eaz049==null || eaz049=="" || aae009==null || aae009==""){
	    	return;
	    }else{
	    	var aac001 = document.all.aac001.value;
	    }
	}
	function eae021Change(){
		var eae021 = document.all.eae021.value;
		if(eae021 == "01"){
			document.all.aae133.value = document.all.aac003.value;
			document.all.aae136.value = document.all.aae135.value;
		}else{
			document.all.aae133.value = "";
			document.all.aae136.value = "";
		}
	}

