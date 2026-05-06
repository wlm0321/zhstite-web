	
	function saveinfo(){
		if(document.all.aac001.value != null && document.all.aac001.value != ""){
			if(document.all.aae016.value=='1' &&
				(document.all.eab004.value == null && document.all.eab004.value == "")){
				alert("调查结束,请输入调查结果!");
				return false;
			}
			if(document.all.ekc001.value == null || document.all.ekc001.value == ""){
				alert("请输入受理单编号!");
				return false;
			}
			if(document.all.aae016.value=='1'){
				document.all.aae016s.value='调查结束';
			}
			else{
				document.all.aae016s.value='调查中';
			}
			var dto={};
				dto.eaz032=document.all.eaz032.value;
				dto.aac001=document.all.aac001.value;
				dto.ekc001=document.all.ekc001.value;
				dto.aae016=document.all.aae016.value;
				dto.eab001=document.all.eab001.value;
				dto.eab002=document.all.eab002.value;
				dto.eab003=document.all.eab003.value;
				dto.eab004=document.all.eab004.value;
				dto.aae013=document.all.aae013.value;
				dto.aae011=document.all.aae011.value;
				dto.aae036=document.all.aae036.value;
			save(dto,savesuccess,null);
		}
		else{
			alert("请选择人员");
		}
	}
	function savesuccess(){
		alert("保存成功");
		window.returnValue=1;
	}
	
	function checkRetrieAdminAudit (response){	
		var aac001 = document.all.aac001.value;
		document.all.aac001.value=response.aac001;
		document.all.eac001.value=response.eac001;
		document.all.aae135.value=response.aae135;
		document.all.aac003.value=response.aac003;
//	 	var aac001= response.aac001;
//	    if(aac001!=""&& aac001 != null && ekc001!=""&& ekc001 != null){
//	    	var bsdto={};
//	      		bsdto.aac001=aac001;
//	      		bsdto.ekc001=ekc001;
//			getPersonInquiryInfo(bsdto,getPersonInquiryInfoSuccess,fail);
//     	 }
	}
	
	function getPersonInquiryInfoSuccess(response){
		if (response.data != null && response.data !='') {
			document.all.eaz032.value=response.data.eaz032;
			document.all.ekc001.value=response.data.ekc001;
			document.all.eab001.value=response.data.eab001;
			document.all.eab002.value=response.data.eab002;
			document.all.eab003.value=response.data.eab003;
			document.all.aae013.value=response.data.aae013;
			document.all.aae011.value=response.data.aae011;
			document.all.aae036.value=response.data.aae036;
			odin.setSelectValue('aae016',response.data.aae016);
			odin.setSelectValue('eab004',response.data.eab004);
		}
	}
	function query(){
		Ext.getCmp("grid1").store.removeAll();
		var querySQL="select a.eaz032,b.aac001,b.eac001,b.aac003,b.aae135,decode(a.aae016,'0','调查中','1','调查状态') aae016s," +
				" a.aae016,a.eab004,a.eab001,a.eab002,a.eab003,a.ekc001,a.aae013 " +
				" from kcz6 a,ac01 b,kci2 c,kci5 d " +
				" where a.aac001=b.aac001 and c.aac001=b.aac001 and c.ekc001=a.ekc001 and d.aaz217=c.aaz217 ";
		if(document.all.eac001.value){
			querySQL=querySQL+" and b.eac001 = '"+document.all.eac001.value+"'";
		} 
		if(document.all.aka130.value){
			querySQL=querySQL+" and d.aka130 = '"+document.all.aka130.value+"'";
		}
		if(document.all.aae036bg.value.toString().replace(/(-)/g,"").length>0){
			querySQL=querySQL+" and to_char(a.aae036,'yyyymmdd') >= " + document.all.aae036bg.value.toString().replace(/(-)/g,"");
		}
		if(document.all.aae036ed.value.toString().replace(/(-)/g,"").length>0){
			querySQL=querySQL+" and to_char(a.aae036,'yyyymmdd') <= " + document.all.aae036ed.value.toString().replace(/(-)/g,"");
		}
		if(document.all.aae016.value){
			querySQL=querySQL+" and a.aae016 = '"+document.all.aae016.value+"'";
		}
		odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
	}
	function doDbClick(grid, rowIndex, colIndex, event){
		var obj ={};
			obj.aac001=grid.store.getAt(rowIndex).get('aac001');
			obj.ekc001=grid.store.getAt(rowIndex).get('ekc001');
			obj.eaz032=grid.store.getAt(rowIndex).get('eaz032');
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/inquiryexpense/InquiryExpense.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:38");	
		if(rs){
  			query();
  		}
	}
	
	function startDate(obj){
		var start1=document.all.aae036bg.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae036bg.value="";
       	}
		var start=document.all.aae036bg.value;
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		if(start>sysdate){
			alert("不能大于当前日期!");  
			document.all.aae036bg.value=sysdate;
			}
		var startDate=document.all.aae036bg.value; 		
	}
	function endDate(obj){
		var start1=document.all.aae036ed.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae036ed.value="";
       	}
		var startTime=document.all.ake010_str.value;
		var end=document.all.aae036ed.value;
		var newdate=new Date();
		var m=newdate.getMonth()+1;m=(m <10?"0"+m:m);
		var d=newdate.getDate();d=(d <10?"0"+d:d);
		var systime=newdate.getFullYear()+"-"+m+"-"+d;
		if(end>systime){
			alert("不能大于当前日期!");
			document.all.aae036ed.value=systime;
			}
		if((end!="")&&(startTime>end)){
			alert("终止时间不能小于开始时间!");
			document.all.aae036ed.value="";
			}
		var endDate=document.all.aae036ed.value;
	}
	function clear(){
		odin.reset();
	}
	
		

