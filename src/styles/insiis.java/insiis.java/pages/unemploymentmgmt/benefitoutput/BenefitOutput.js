 var aac001;
var CanSave=false;
var flag = false;

function doChangeDate(obj){
	var date=obj.value;
	if(date!=null && date!=""){
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2);
	}
}


//str前后的空格除去
function trim(str)
{
    var returnstr="";
    if(str == "")
       return "";
    var i = 0;
    for(i = 0;i<str.length;i++)
    {
        if(str.charAt(i) == ' ')
        {
            continue;
         }
        break;
    }
	//str = "" + str;
    str = str.substring(i,str.length);
    if(str =="")
       return "";
    for(i=str.length-1;i>=0;i--)
    {
        if(str.charAt(i)==' ')
        {
            continue;
         }
         break;
     }
     returnstr = str.substring(0,i+1);
     return returnstr;
}
	//check empty
function isEmpty(e){
 var newString  = trim(e);
 if(newString==null||newString=="")
   return true;
 else
   return false;
}


    function check(){
      if(isEmpty(document.all.aac001.value)){
       alert("请选择失业人员信息");
       return false;
      }     
      if(isEmpty(document.all.eac071.value)){
       alert("请选择转移类型");
       return false;
      } 	  
	   return true;
    }


	function save(){
	
      if(check()){  	
      	if(!flag){
			odin.alert("请先点击[计算]按钮计算待遇！");
			return;
		}

		 var data=odin.getGridJsonData("gridItem");
	  	odin.submit(document.BenefitOutputForm,doSaveSuccess,doSaveFail);
	  }
	}
  
    
    function doReset(){
    	odin.reset();
    }
/*
计算失业核定待遇
*/	
	function checkReg(){

		var aac001 = document.all.aac001.value;
		var eje001 = document.all.eje001.value;
		var eje002=0;
		var ajc092 = document.all.ajc092.value;
		var ajc059 = document.all.ajc059.value;
		var ejc006 = document.all.ejc006.value;
		var eac071 = document.all.eac071.value;
		if(check()){
		
		calcUnemploymentBenefit(aac001,ajc092,ajc059,ejc006,eje002,eje001,eac071,calcUnemploymentBenefitSuccess,calcUnemploymentBenefitFail);	
		}	
		//flag=true;	
		//calcTotalMonths(aac001,calcTotalMonthsSuccess,calcTotalMonthsFail);
	}
	
   
	function calcUnemploymentBenefitSuccess(response){
		 document.all.ajc076.value= response.data.ajc076;//转移金额 
		 document.all.ajc151.value= response.data.ajc151;//失业金标准
		 document.all.ejc002.value= response.data.ejc002;//转移月数
		 document.all.ejc003.value= response.data.ejc003;//转移金额 
	}
	function calcUnemploymentBenefitFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
/*
选择人员后，判断该人员是否享受失业待遇，是否进行失业登记,没有登记过的不能进行失业待遇核定
*/	
	function doSelect(record){
	  	aac001 = record.aac001;
	   document.all.aac001.value= record.aac001;
	   document.all.eje002.value= 0;	
       //判断是否进行过失业待遇登记
	    if(!isEmpty(document.all.aac001.value)){     
			checkUnemploymentReg(aac001,calcUnemploymentCheckSuccess,calcUnemploymentCheckFail);		
		}
    }
	
	function calcUnemploymentCheckSuccess(response){
		
//		getEad184(null,getSuccess,calcUnemploymentCheckFail);

		document.all.ead184.value=response.data.ead184;

   		calcTotalMonths(aac001,calcTotalMonthsSuccess,calcTotalMonthsFail);

	}

	function calcTotalMonthsSuccess(response){ 
		
		document.all.ajc092.value=response.data.ajc092;
		document.all.ejc006.value=response.data.ejc006;
		document.all.ajc059.value=response.data.ajc059;
		//document.all.aab001.value=response.data.aab001;
   		//aab001Change();
		var payFeeLst=response.data.payFeeLst;
		var gridItemStore=Ext.getCmp("gridItem").store;
		var itemData = new Array(payFeeLst.length);		
    	for(var i=0;i<payFeeLst.length;i++){
			itemData[i] = new Ext.data.Record({});
			itemData[i].data.aaz001 = payFeeLst[i].aaz001;
			itemData[i].data.aab001 = payFeeLst[i].aab001;
			itemData[i].data.aab004 = payFeeLst[i].aab004;
			//对以前做过失业登记的人显示失业登记
			if(payFeeLst[i].flag=='1'){
				itemData[i].data.ejc013="02";
			}else{
				itemData[i].data.ejc013="";
			}
			//加杠
			itemData[i].data.aae041 = new String(parseInt(new String(payFeeLst[i].aae041).substr(0,4)))+"-"+(new String(payFeeLst[i].aae041)).substr(4,2);		
			itemData[i].data.aae042 = new String(parseInt(new String(payFeeLst[i].aae042).substr(0,4)))+"-"+(new String(payFeeLst[i].aae042)).substr(4,2);
			
			itemData[i].data.ajc092 = payFeeLst[i].ajc092;
			itemData[i].data.ejc006 = payFeeLst[i].ejc006;
//			itemData[i].data.ejc013 = '';
		}
		gridItemStore.removeAll();
		gridItemStore.add(itemData);	
		
		var aac001 = document.all.aac001.value;
		var ajc092 = document.all.ajc092.value;
		var ajc059 = document.all.ajc059.value;
		var ejc006 = document.all.ejc006.value;
		var eje001 = document.all.eje001.value;
	 	var eje002=0;
	 	var eac071 = document.all.eac071.value;
	 	var ejc012 = document.all.ejc012.value;
		calcUnemploymentBenefit(aac001,ajc092,ajc059,ejc006,eje002,eje001,eac071,ejc012,calcUnemploymentBenefitSuccess,calcUnemploymentBenefitFail);	
		
	}

	function calcTotalMonthsFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}

	function calcUnemploymentBenefitFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}


	function calcUnemploymentBenefitSuccess(response){
		document.all.ajc151.value= response.data.ajc151;//本次核定失业金
		document.all.ejc002.value= response.data.ajc097;
		document.all.ejc003.value= response.data.eac046;
		document.all.ajc076.value= response.data.ajc076;//转移金额 
		
		
		
//		document.all.ajc076.value= response.data.ajc076;//本次核定医疗补助金
//		document.all.ajc097.value= response.data.ajc097;//本次核定享受月数
		//document.all.eac046.value= response.data.eac046;
		//document.all.aaa111.value= response.data.aaa111;
		//document.all.ejc017.value= response.data.ejc017;
		
		
//		//加杠
//		document.all.eae007.value=new String(parseInt(new String(response.data.eae007).substr(0,4)))+"-"+(new String(response.data.eae007)).substr(4,2);
//		document.all.eae007t.value=new String(parseInt(new String(response.data.eae007).substr(0,4)))+"-"+(new String(response.data.eae007)).substr(4,2);
//
//		
//		if(document.all.retireYM.value<response.data.eae008){
//			document.all.eae008.value=new String(parseInt(new String(document.all.retireYM.value).substr(0,4)))+"-"+(new String(document.all.retireYM.value)).substr(4,2);		
//			document.all.eae008t.value=new String(parseInt(new String(document.all.retireYM.value).substr(0,4)))+"-"+(new String(document.all.retireYM.value)).substr(4,2);		
//		
//		}else{		
//			document.all.eae008.value=new String(parseInt(new String(response.data.eae008).substr(0,4)))+"-"+(new String(response.data.eae008)).substr(4,2);
//			document.all.eae008t.value=new String(parseInt(new String(response.data.eae008).substr(0,4)))+"-"+(new String(response.data.eae008)).substr(4,2);		
//			
//		}
	//	canSave = true;
	}



	function calcUnemploymentCheckFail(response){
	odin.showErrorMessage(response);
	}	
function doSaveSuccess(response){
	alert("失业待遇转出成功！");
	print(response.data);
	odin.reset();
}

function doSaveFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}
	function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "1"){	//单位代发
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
		}
		if(aae145 == "0"){	//社保直接发放
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
		}
		if(aae145 == "2"){	//银行委托发放
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
		}
		if(aae145 == "3"){	//委托邮寄发放
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
		}
	
	}

function print(aaz002){
	if(confirm("是否打印失业保险金转移单？")){
		odin.billPrint("JX02010021","","YWRZID "+aaz002,true);
	}
}
function eac071Change(){
	if(document.all.eac071.value=="2"){
		odin.setSelectValue("eje001","1");
	}else if(document.all.eac071.value=="3"){
		odin.setSelectValue("eje001","1.5");
	}
	
	
	CanSave=false;
	
}

function query(){}
function clear(){}
function compute(){
	var aac001 = document.all.aac001.value;
		var eje001 = document.all.eje001.value;
		var eje002=0;
		var ajc092 = document.all.ajc092.value;
		var ajc059 = document.all.ajc059.value;
		var ejc006 = document.all.ejc006.value;
		var eac071 = document.all.eac071.value;
		var ejc012 = document.all.ejc012.value;
		CanSave=true;
		flag = true;
		if(check()){
		
		calcUnemploymentBenefit(aac001,ajc092,ajc059,ejc006,eje002,eje001,eac071,ejc012,calcUnemploymentBenefitSuccess,calcUnemploymentBenefitFail);	
		}
		
}


	/////////////添加////////////
 function doAdd(){
    	odin.addGridRowData('gridItem',{ejc013:'',aaz001:0,aab001:0,aab004:"",aae041:000000,aae042:00,ajc092:0,ejc006:0});  
    	CanSave=false;
 }
	/////////////////////减少一行银行账号////////////////////////////////////////
    function doCancel(){
			odin.confirm('是否删除选中行？',showResult2,'提示');
    }  

	
	function doCount(e){
		var field = e.field;//变更列列名
        var originalValue = e.originalValue;//变更前的值
        var value = e.value;//变更后的值
        var grid = e.grid;
        var row = e.row;
        var column = e.column;
		var rowData = grid.store.getAt(row);
         odin.afterEditForEditGrid(e);
          var ajc092;
          var ejc006;
          
        if(field=='ajc092')
        {   	
//        	 ajc092=document.all.ajc092.value;
//        	 ajc092=parseInt(ajc092)+parseInt(value)-parseInt(originalValue);
        	 
        	 	var 	cc=0;
        	 	var grid22=Ext.getCmp('gridItem').store;
					for(var i=0;i<grid22.data.length;i++){
						if(grid22.data.itemAt(i).get('ejc013')!='01' || grid22.data.itemAt(i).get('ejc013')==null)  { 
								//城镇						
									cc=parseInt(grid22.data.itemAt(i).get('ajc092'))+parseInt(cc);																						
							}   	
     	  			}     	
     	  			document.all.ajc092.value=cc;	
        
        }
        
        if(field=='ejc006')
        {
//        	ejc006=document.all.ejc006.value;
//        	ejc006=parseInt(ejc006)+parseInt(value)-parseInt(originalValue);
        	
        	var 	dd=0;
        	var grid22=Ext.getCmp('gridItem').store;
					for(var i=0;i<grid22.data.length;i++){
					if(grid22.data.itemAt(i).get('ejc013')!='01' || grid22.data.itemAt(i).get('ejc013')==null)  { 							
								//农村
									dd=parseInt(grid22.data.itemAt(i).get('ejc006'))+parseInt(dd);																		
							}   	
     	  			}     	
     	  			document.all.ejc006.value=dd;		
        }
        
         if(field=='ejc013') {  		     		
        			var grid22=Ext.getCmp('gridItem').store;
        			var 	aa=0,bb=0;
					for(var i=0;i<grid22.data.length;i++){
					if(grid22.data.itemAt(i).get('ejc013')!='01')  { 
								//城镇						
									aa=parseInt(grid22.data.itemAt(i).get('ajc092'))+parseInt(aa);							
								//农村
									bb=parseInt(grid22.data.itemAt(i).get('ejc006'))+parseInt(bb);																		
							}   	
     	  			}     	
     	  			document.all.ajc092.value=aa;	
     	  			document.all.ejc006.value=bb;		
        }
        
 
        odin.afterEditForEditGrid(e);
	}
	


