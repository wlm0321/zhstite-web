	var aac001;
	var aae135;
	var aac003;
	var aa;
	var bb;
	var ejc001
	var canPrint = false; 
function checkEnterbenefitConfirm(response){
	 aac001=response.aac001; 	
	 aae135=response.aae135; 
	 aac003=response.aac003; 
	 document.all.aac001.value=response.aac001; 	  
}

	
function doQuery(){
	 aa=document.all.aa.value;
	 bb=document.all.bb.value;
	ejc001=document.all.ejc001.value;
	if(aa==null){
		aa='';
	}
	if(aae135==null){
		aae135='';
	}
	if(aac003==null){
		aac003='';
	}
	if(ejc001==null){
		ejc001='';
	}	
	if(bb==null){
		bb='';
	}
	if(aac001==null){
		aac001='';
	}
	 findInfomation(aac001,aae135,aac003,ejc001,aa,bb,getInfoSuccess,failfun);
}
function getInfoSuccess(response){	
		canPrint = true; 
		  var aaa=0;
		  var bbb=0;
			var addStore = Ext.getCmp('list').store;		
			if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aac003 = response.data[i].aac003;
				addData[i].data.ejc001 = response.data[i].ejc001;
				addData[i].data.aae135 = response.data[i].aae135;
				addData[i].data.eac046 = response.data[i].eac046;				
				addData[i].data.ejc007 =  new String(parseInt(new String(response.data[i].ejc007).substr(0,4)))+"-"+(new String(response.data[i].ejc007)).substr(4,2)+"-"+(new String(response.data[i].ejc007)).substr(6,2);
				addData[i].data.aae013 = response.data[i].aae013;
				addData[i].data.ejc004 = response.data[i].ejc004;
				addData[i].data.xh = response.data[i].xh;	
				aaa=aaa+1;					
				bbb=bbb+response.data[i].eac046;			
			}
			addStore.removeAll();
			addStore.add(addData);
		}else{
			addStore.removeAll();
				}	
				
			document.all.tolnum.value=aaa;	
			document.all.tolcount.value=bbb;		
				
	}

function failfun(response){				
		odin.showErrorMessage(response);	
		odin.reset();
	}

function print(){
		
		if(!canPrint){
			alert("请先查询,再打印！");
			return;
		}
	
		aa=new String(new String(aa).substr(0,4))+(new String(aa)).substr(5,2)+(new String(aa)).substr(8,2);
		bb=new String(new String(bb).substr(0,4))+(new String(bb)).substr(5,2)+(new String(bb)).substr(8,2);
		if(document.all.aac001.value==null || document.all.aac001.value==''){
			aac001=0;
		}
		if(aa==''){
			aa='20000101';
		}
		if(bb==''){
			aa='20151201';
		}
		if(confirm("是否打印“农民工一次性补助信息”")){					
			odin.reportPrint("JX02030024","Q001"," RYID "+aac001+" AA "+aa+" BB "+bb+" EJC001 "+ejc001);
			odin.reset();									
		}

}

function defaultSumRender(v, params, data){
	return odin.round(v,2);
}


 function doChangeDate(obj){
		var date=obj.value;
		if(date==""){
			return;
		}
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2)+"-"+date.substr(6,2);

    }
	function expExcelData1(){
		expExcel("list");
	} 	

